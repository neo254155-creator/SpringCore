package com.lifecycle.interf;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class inter implements InitializingBean ,DisposableBean{
public String name;
public int value ;


public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}

public int getValue() {
	return value;
}
public void setValue(int value) {
	this.value = value;
}
@Override
public String toString() {
	return "inter [name=" + name + ", value=" + value + "]";
}
@Override
public void afterPropertiesSet() throws Exception {	
}

@Override
public void destroy() throws Exception {	
}
}
