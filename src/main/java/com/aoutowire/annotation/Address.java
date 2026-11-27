package com.aoutowire.annotation;

public class Address
{
private String state;
private String pin;

public String getState() {
	return state;
}

public void setState(String state) {
	System.out.println("Setting with setter");
	this.state = state;
}

public String getPin() {
	return pin;
}

public void setPin(String pin) {
	this.pin = pin;
}

public Address(String state, String pin) {
	
	super();
	this.state = state;
	this.pin = pin;
	System.out.println("Setting with constructors");
}

public Address() {
	super();
}

@Override
public String toString() {
	return "Address [state=" + state + ", pin=" + pin + "]";
}


}
