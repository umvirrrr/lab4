package com.ontariotechu.sofe3980U;

import java.io.FileReader;
import com.opencsv.CSVReader;

public class App {

	public static void main(String[] args) {
		String filePath = "model.csv";
		double ce = 0.0;
		int[][] confusionMatrix = new int[5][5];
		int n = 0;

		try {
			CSVReader reader = new CSVReader(new FileReader(filePath));
			String[] line;

			reader.readNext(); // skip header

			while ((line = reader.readNext()) != null) {
				int actualClass = Integer.parseInt(line[0]); // 1 to 5

				double[] probs = new double[5];
				for (int i = 0; i < 5; i++) {
					probs[i] = Double.parseDouble(line[i + 1]);
				}

				ce += -Math.log(probs[actualClass - 1]);

				int predictedClass = 1;
				double maxProb = probs[0];
				for (int i = 1; i < 5; i++) {
					if (probs[i] > maxProb) {
						maxProb = probs[i];
						predictedClass = i + 1;
					}
				}

				confusionMatrix[predictedClass - 1][actualClass - 1]++;
				n++;
			}

			reader.close();

			ce /= n;

			System.out.println("CE = " + ce);
			System.out.println("Confusion matrix");
			System.out.println("\t\ty=1\ty=2\ty=3\ty=4\ty=5");

			for (int i = 0; i < 5; i++) {
				System.out.print("y^=" + (i + 1));
				for (int j = 0; j < 5; j++) {
					System.out.print("\t" + confusionMatrix[i][j]);
				}
				System.out.println();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}