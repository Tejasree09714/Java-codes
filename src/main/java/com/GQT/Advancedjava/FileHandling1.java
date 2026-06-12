package com.GQT.Advancedjava;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileHandling1 {
	public static void main(String[] args) throws IOException {
		String p1="C:\\Users\\hp\\OneDrive\\GQT\\input.txt";
		String p2="C:\\Users\\hp\\OneDrive\\GQT\\output.txt";
		FileInputStream fis=new FileInputStream(p1);
		int temp;
		FileOutputStream fos=new FileOutputStream(p2);
		while((temp=fis.read())!=-1) {
			fos.write(temp);
		}
		fis.close();
		fos.close(); 
	}

}


