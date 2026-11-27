package com.springcore.Const;

import java.util.List;

public class construct {
	public String name;
	public int id;
	public String project;
	public Job role;
	public List<Integer> phno;

	public construct(String name, int id, String project, Job role, List<Integer> phno) {
		this.name = name;
		this.id = id;
		this.project = project;
		this.role = role;
		this.phno = phno;
	}

	@Override
	public String toString() {
		return "[name=" + name + ", id=" + id + ", project=" + project + ", role=" + role + ", phno=" + phno
				+ "]";
	}
	public void show() {
		System.out.println("SPRING BOOT");
	}
}
