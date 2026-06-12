package com.GQT.Advancedjava;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Cricketer implements Serializable{   //serialization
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
public class FileHandling6 {
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		String p1="";
		FileInputStream fis=new FileInputStream(p1);	
		ObjectInputStream ois=new ObjectInputStream(fis);
		Cricketer c1= (Cricketer)ois.readObject();
		c1.Display();
	}
}

