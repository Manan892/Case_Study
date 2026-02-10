package caseStudy;

public class RunwayLength {
	private double v;
	private double a;
	private double length;
	public void setV(double v) {
		this.v = v;
	}
	public void setA(double a) {
		this.a = a;
	}
	public double getLength() {
		return length;
	}
	public void setLength() {
		length = (v*v)/(2*a);
	}
}
