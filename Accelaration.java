package caseStudy;

public class Accelaration {
	private double vi;
	private double vf;
	private double t;
	private double acc;
	public void setVI(double vi) {
		this.vi = vi;
	}
	public void setVF(double vf) {
		this.vf = vf;
	}
	public void setT(double t) {
		this.t = t;
	}
	public void setAcc() {
		acc = (vf-vi)/t;
	}
	public double getAcc() {
		return acc;
	}
}
