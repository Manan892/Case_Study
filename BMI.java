package caseStudy;

public class BMI {
	private double weight;
	private double height;
	private double BMI;
	public void setWeight(double weight) {
		this.weight = weight;
	}
	public void setHeight(double height) {
		this.height = height;
	}
	public double getBMI() {
		return BMI;
	}
	public void setBMI() {
		BMI = (0.45359237*weight)/(0.0254*0.0254*height*height);
	}
}
