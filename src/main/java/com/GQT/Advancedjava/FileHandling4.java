package com.GQT.Advancedjava;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileHandling4 {
	public static void main(String[] args) throws IOException {
		String p1="C:\\Users\\hp\\OneDrive\\Pictures\\cat.jpg";
		String p2="C:\\Users\\hp\\OneDrive\\Pictures\\cat1.jpg";
		FileInputStream fis=new FileInputStream (p1);
		BufferedInputStream bis=new BufferedInputStream (fis);
		int temp;
		FileOutputStream fos=new FileOutputStream(p2);
		BufferedOutputStream bos=new BufferedOutputStream(fos);
		while((temp=bis.read())!=-1) {
			bos.write(temp);
		}
		bis.close();
		bos.close();
		fis.close();
		fos.close(); 
	}

}


