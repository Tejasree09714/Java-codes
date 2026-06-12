package com.GQT.Advancedjava;
import java.io.IOException;

class Cricketer1 {   
	String name;
	String country;
	int runs;
	int crickets;
	int catches;
	public Cricketer1(String name,String country,int runs,int crickets,int catches) {
		super();
		this.name=name;
		this.country=country;
		this.runs=runs;
		this.crickets=crickets;
		this.catches=catches;
	}
	void Display() {
		System.out.println(name);
		System.out.println(country);
		System.out.println(runs);
		System.out.println(crickets);
		System.out.println(catches);
	}
}
public class FileHandling5 {
	public static void main(String[] args) throws IOException {
		Cricketer c1=new Cricketer("virat","india",19000,20,300);
		c1.Display();
	}
}