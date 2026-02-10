package caseStudy;
import java.util.Scanner;
import caseStudy.*;

public class MainMethod {
	public static double rightValue(double a,double l,Scanner sc) {
		while(a<l) {
			System.out.print("Enter correct value: ");
			a = sc.nextDouble();
		}
		return a;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the question number: ");
				switch(sc.nextInt()) {
					case 1:
						Accelaration acc = new Accelaration();
						System.out.print("Enter the initial velocity: ");
						double temp = rightValue(sc.nextDouble(),0,sc);
						acc.setVI(temp);
						System.out.print("Enter the final velocity: ");
						temp = rightValue(sc.nextDouble(),0,sc);
						acc.setVF(temp);
						System.out.print("Enter the time: ");
						temp = rightValue(sc.nextDouble(),0,sc);
						acc.setT(temp);
						acc.setAcc();
						System.out.print("The average acceleration is " + acc.getAcc());
						break;
					case 2:
						CalculateEnergy ce = new CalculateEnergy();
						System.out.print("Enter the initial temperature: ");
						double temp1 = rightValue(sc.nextDouble(),0,sc);
						ce.setInitialTemp(temp1);
						System.out.print("Enter the final temperature: ");
						temp1 = rightValue(sc.nextDouble(),ce.getInitialTemp(),sc);
						ce.setFinalTemp(temp1);
						System.out.print("Enter the mass: ");
						temp1 = rightValue(sc.nextDouble(),0,sc);
						ce.setMass(temp1);
						ce.setEnergy();
						System.out.print("The average acceleration is " + ce.getEnergy());
						break;
					case 3:
						RunwayLength rn = new RunwayLength();
						System.out.print("Enter the velocity: ");
						double temp2 = rightValue(sc.nextDouble(),0,sc);
						rn.setV(temp2);
						System.out.print("Enter the acceleration: ");
						temp2 = rightValue(sc.nextDouble(),0,sc);
						rn.setA(temp2);
						rn.setLength();
						System.out.print("The length of the runway is " + rn.getLength());
						break;
					case 4:
						BMI bmi = new BMI();
						System.out.print("Enter your weight in pounds: ");
						double temp3 = rightValue(sc.nextDouble(),0,sc);
						bmi.setWeight(temp3);
						System.out.print("Enter your height in inches: ");
						temp3 = rightValue(sc.nextDouble(),0,sc);
						bmi.setHeight(temp3);
						bmi.setBMI();
						System.out.print("The length of the runway is " + bmi.getBMI());
						break;
					case 5:
						OverlappingRecatngles[] a = new OverlappingRecatngles[2];
						for(int i=0;i<2;i++) {
							System.out.println("Rectangle-"+ (i+1));
							System.out.print("Enter x co-ordinate of center: ");
							double temp4 = sc.nextDouble();
							a[i].setX(temp4);
							System.out.print("Enter y co-ordinate of center: ");
							temp4 = sc.nextDouble();
							a[i].setY(temp4);
							System.out.print("Enter width: ");
							temp4=rightValue(sc.nextDouble(),0,sc);
							a[i].setWidth(temp4);
							System.out.print("Enter height: ");
							temp4=rightValue(sc.nextDouble(),0,sc);
							a[i].setHeight(temp4);
						}
						double r1Left   = a[0].getX()-a[0].getWidth()/2;
						double r1Right  = a[0].getX()+a[0].getWidth()/2;
						double r1Top    = a[0].getY()+a[0].getHeight()/2;
						double r1Bottom = a[0].getY()-a[0].getHeight()/2;
						double r2Left   = a[1].getX()-a[1].getWidth()/2;
						double r2Right  = a[1].getX()+a[1].getWidth()/2;
						double r2Top    = a[1].getY()+a[1].getHeight()/2;
						double r2Bottom = a[1].getY()-a[1].getHeight()/2;
						if (r2Left >= r1Left && r2Right <= r1Right &&
					            r2Bottom >= r1Bottom && r2Top <= r1Top) {
					            System.out.println("r2 is inside r1");
					        } else if (r1Left <= r2Right && r1Right >= r2Left &&
					                   r1Top >= r2Bottom && r1Bottom <= r2Top) {
					            System.out.println("r2 overlaps r1");
					        } else {
					            System.out.println("r2 does not overlap r1");
					        }

						break;
					case 6:
						System.out.print("Enter how many rows/coloms you want: ");
						int n = (int)rightValue(sc.nextDouble(),0,sc);
						for (int i = 0; i < n; i++) {

				            // spaces for pyramid shape
				            for (int s = 0; s < n - i - 1; s++) {
				                System.out.print("  ");
				            }

				            int num = 1;

				            // left side (increasing powers of 2)
				            for (int j = 0; j <= i; j++) {
				                System.out.print(num + " ");
				                num = num * 2;
				            }

				            // right side (decreasing powers of 2)
				            num = num / 4;
				            for (int j = 0; j < i; j++) {
				                System.out.print(num + " ");
				                num = num / 2;
				            }
				            System.out.println();
						}    
						break;
					case 7:
						int totalThrows = 1000000;
				        int oddCount = 0;

				        for (int i = 0; i < totalThrows; i++) {

				            // Generate random point in square [-1,1] x [-1,1]
				            double x = Math.random() * 2 - 1;
				            double y = Math.random() * 2 - 1;

				            // Check odd-numbered regions (Quadrant I and III)
				            if ((x > 0 && y > 0) || (x < 0 && y < 0)) {
				                oddCount++;
				            }
				        }

				        double probability = (double) oddCount / totalThrows;

				        System.out.println("Number of throws: " + totalThrows);
				        System.out.println("Points in odd-numbered regions: " + oddCount);
				        System.out.println("Estimated Probability: " + probability);
						break;
					default:
						System.out.println("The question number does not exist.");
				}
		sc.close();
	}
}
