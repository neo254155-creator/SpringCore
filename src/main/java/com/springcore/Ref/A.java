package com.springcore.Ref;

public class A {
	public int getX() {
		return x;
	}
	public A(int x, B obj) {
		super();
		this.x = x;
		this.obj = obj;
	}
	public void setX(int x) {
		this.x = x;
	}
	public B getObj() {
		return obj;
	}
	public void setObj(B obj) {
		this.obj = obj;
	}
	public int x;
	public B obj ;
	@Override
	public String toString() {
		return "A [x=" + x + ", obj=" + obj + ", getX()=" + getX() + ", getObj()=" + getObj() + ", getClass()="
				+ getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}
	public A() {
		super();
		// TODO Auto-generated constructor stub
	}
}
