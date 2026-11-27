package com.springcore.Ref;

public class B {
public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

public int y;

@Override
public String toString() {
	return "B [y=" + y + ", getY()=" + getY() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode()
			+ ", toString()=" + super.toString() + "]";
}

public B() {
	super();
	// TODO Auto-generated constructor stub
}

public B(int y) {
	super();
	this.y = y;
}
}