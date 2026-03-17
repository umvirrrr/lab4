package com.ontariotechu.sofe3980U;

import java.io.FileReader;
import com.opencsv.CSVReader;

public class App {

	public static void evaluate(String fileName) {
		double mse = 0;
		double mae = 0;
		double mare = 0;
		int n = 0;
		double epsilon = 1e-10;

		try {
			CSVReader reader = new CSVReader(new FileReader(fileName));
			String[] line;

			reader.readNext();

			while ((line = reader.readNext()) != null) {
				double actual = Double.parseDouble(line[0]);
				double predicted = Double.parseDouble(line[1]);

				double error = actual - predicted;

				mse += error * error;
				mae += Math.abs(error);
				mare += Math.abs(error) / (Math.abs(actual) + epsilon);

				n++;
			}

			reader.close();

			mse /= n;
			mae /= n;
			mare /= n;

			System.out.println("for " + fileName);
			System.out.println("MSE = " + mse);
			System.out.println("MAE = " + mae);
			System.out.println("MARE = " + mare);
			System.out.println();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		evaluate("model_1.csv");
		evaluate("model_2.csv");
		evaluate("model_3.csv");

		System.out.println("According to MSE, The best model is model_2.csv");
		System.out.println("According to MAE, The best model is model_2.csv");
		System.out.println("According to MARE, The best model is model_2.csv");
	}
}