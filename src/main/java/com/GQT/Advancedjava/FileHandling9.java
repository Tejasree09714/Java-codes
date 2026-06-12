package com.GQT.Advancedjava;

import java.io.File;
import java.io.IOException;

public class FileHandling9 {

	public static void main(String[] args) throws IOException {
		String p1="C:\\Users\\hp\\OneDrive\\GQT\\File2.txt";
		File f1=new File(p1);
		f1.createNewFile();	//creates the file in the specified path
		System.out.println(f1.exists());	//checks if the file present in the path or not
		System.out.println(f1.canExecute());		//checks if the file is have execute rights or not
		System.out.println(f1.canWrite());	//checks if the file is have write access or not
		System.out.println(f1.canRead());	//
		System.out.println(f1.getAbsoluteFile());
		System.out.println(f1.getCanonicalPath());
		System.out.println(f1.getFreeSpace());
		System.out.println(f1.getName());
		System.out.println(f1.getParent());
		System.out.println(f1.getPath());
		System.out.println(f1.getTotalSpace());
		System.out.println(f1.getUsableSpace());
		System.out.println(f1.hashCode());
		System.out.println(f1.isAbsolute());	//checks if it is an absolute path
		System.out.println(f1.isDirectory());	//checks if the path points to directory
		System.out.println(f1.isFile());	//checks if the path points to file
		System.out.println(f1.isHidden());	//checks if the path points to the hidden file
		File f2=new File("C:\\Users\\hp\\OneDrive\\GQT\\hidden.txt");
		System.out.println(f2.isHidden());
		System.out.println(f1.lastModified());	//last modidfied value in terms of long
		System.out.println(f1.length());
		//File f3=new File("C:\\Users\\hp\\OneDrive\\GQT\\File2.txt");
		//System.out.println(f1.renameTo(f3));
		//System.out.println(f1.exists());
	}

}
