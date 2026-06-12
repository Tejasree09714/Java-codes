package com.GQT.Advancedjava;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Cricketer implements Serializable{   //Deserialization
	String name;
	String country;
	int runs;
	int crickets;
	int catches;
	public Cricketer(String name,String country,int runs,int crickets,int catches) {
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
public class FileHandling7 {
	public static void main(String[] args) throws IOException {
		Cricketer c1=new Cricketer("virat","india",19000,20,300);
		c1.Display();
		FileOutputStream fos=new FileOutputStream("C:\\Users\\hp\\OneDrive\\GQT\\File.txt");
		ObjectOutputStream oos=new ObjectOutputStream(fos);
		oos.writeObject(c1);
	}
}

