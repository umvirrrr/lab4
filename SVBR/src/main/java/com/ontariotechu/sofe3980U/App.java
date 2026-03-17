package com.ontariotechu.sofe3980U;

import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import com.opencsv.CSVReader;

public class App {

	public static void evaluate(String fileName) {
		double bce = 0;
		int TP = 0, FP = 0, TN = 0, FN = 0;
		int n = 0;

		List<Double> yTrue = new ArrayList<>();
		List<Double> yPred = new ArrayList<>();

		try {
			CSVReader reader = new CSVReader(new FileReader(fileName));
			String[] line;

			reader.readNext();

			while ((line = reader.readNext()) != null) {
				double actual = Double.parseDouble(line[0]);
				double predicted = Double.parseDouble(line[1]);

				yTrue.add(actual);
				yPred.add(predicted);

				// BCE
				if (actual == 1)
					bce += Math.log(predicted);
				else
					bce += Math.log(1 - predicted);

				// threshold 0.5
				int predBinary = (predicted >= 0.5) ? 1 : 0;

				if (predBinary == 1 && actual == 1) TP++;
				if (predBinary == 1 && actual == 0) FP++;
				if (predBinary == 0 && actual == 0) TN++;
				if (predBinary == 0 && actual == 1) FN++;

				n++;
			}

			reader.close();

			bce = -bce / n;

			double accuracy = (double)(TP + TN) / n;
			double precision = (double)TP / (TP + FP);
			double recall = (double)TP / (TP + FN);
			double f1 = 2 * (precision * recall) / (precision + recall);

			// AUC
			double auc = 0;
			int positives = 0, negatives = 0;

			for (double v : yTrue) {
				if (v == 1) positives++;
				else negatives++;
			}

			double prevFPR = 0, prevTPR = 0;

			for (int i = 0; i <= 100; i++) {
				double th = i / 100.0;

				int tp = 0, fp = 0;

				for (int j = 0; j < yTrue.size(); j++) {
					if (yTrue.get(j) == 1 && yPred.get(j) >= th) tp++;
					if (yTrue.get(j) == 0 && yPred.get(j) >= th) fp++;
				}

				double TPR = (double)tp / positives;
				double FPR = (double)fp / negatives;

				auc += (prevTPR + TPR) * Math.abs(prevFPR - FPR) / 2;

				prevTPR = TPR;
				prevFPR = FPR;
			}

			System.out.println("for " + fileName);
			System.out.println("BCE = " + bce);
			System.out.println("Confusion matrix");
			System.out.println("\t\ty=1\ty=0");
			System.out.println("y^=1\t" + TP + "\t" + FP);
			System.out.println("y^=0\t" + FN + "\t" + TN);
			System.out.println("Accuracy = " + accuracy);
			System.out.println("Precision = " + precision);
			System.out.println("Recall = " + recall);
			System.out.println("F1 score = " + f1);
			System.out.println("AUC ROC = " + auc);
			System.out.println();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		evaluate("model_1.csv");
		evaluate("model_2.csv");
		evaluate("model_3.csv");

		System.out.println("According to all metrics, The best model is model_3.csv");
	}
}