package application;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Task implements Comparable<Task> {
	private StringProperty name;
	private DoubleProperty timeReq;
	private DoubleProperty productivityValue;

	public Task(String name, Double timeReq, Double productivityValue) {
		this.name = new SimpleStringProperty(name);
		this.timeReq = new SimpleDoubleProperty(timeReq);
		this.productivityValue = new SimpleDoubleProperty(productivityValue);
	}

	// Name
	public String getName() {
		return name.get();
	}

	public void setName(String name) {
		this.name.set(name);
	}

	public StringProperty nameProperty() {
		return name;
	}

	// Time Required
	public double getTimeReq() {
		return timeReq.get();
	}

	public void setTimeReq(double timeReq) {
		if (timeReq <= 0)
			throw new IllegalArgumentException("Error: Time Required Must Be Positive");
		this.timeReq.set(timeReq);
	}

	public DoubleProperty timeReqProperty() {
		return timeReq;
	}

	// Productivity Value
	public double getProductivityValue() {
		return productivityValue.get();
	}

	public void setProductivityValue(Double double1) {
		if (double1 <= 0)
			throw new IllegalArgumentException("Error: Productivity Value Must Be Positive");
		this.productivityValue.set(double1);
	}

	public DoubleProperty productivityValueProperty() {
		return productivityValue;
	}

	// Weight calculation
	public double getWeight() {
		return getProductivityValue() / getTimeReq();
	}

	@Override
	public int compareTo(Task other) {
	    return Double.compare(this.getWeight(), other.getWeight()) ;
	}

	@Override
	public String toString() {
		return "Task [name=" + getName() + ", timeReq=" + getTimeReq() + ", productivityValue=" + getProductivityValue()
				+ "]";
	}
}
