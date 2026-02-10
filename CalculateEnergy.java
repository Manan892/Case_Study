package caseStudy;

public class CalculateEnergy {
	private double mass;
	private double initialTemp;
	private double finalTemp;
	private double energy;
	public void setMass(double mass) {
		this.mass = mass;
	}
	public void setInitialTemp(double initialTemp) {
		this.initialTemp = initialTemp;
	}
	public double getInitialTemp() {
		return initialTemp;
	}
	public void setFinalTemp(double finalTemp) {
		this.finalTemp = finalTemp;
	}
	public void setEnergy() {
		energy = mass*(finalTemp-initialTemp)*4184;
	}
	public double getEnergy() {
		return energy;
	}
}
