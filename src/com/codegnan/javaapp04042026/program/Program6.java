package com.codegnan.javaapp04042026.program;

import static java.lang.System.out;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

import com.codegnan.javaapp04042026.entity.Product;
public class Program6 {
	public static void main(String[] args) {
		Product product =new Product();
		product.setProductId(101);
		product.setProductName("Maggi Vegetable Noodles");
		product.setPrice(15);
		
		ObjectOutputStream oos = null;
		FileOutputStream fos = null;
		
		try {
			File file = new File("C:\\Codegnan\\abcd.txt");
			fos = new FileOutputStream(file);
			oos = new ObjectOutputStream(fos);
			oos.writeObject(product);
			System.out.println("Done");
		}catch(FileNotFoundException fnfEx) {
			fnfEx.printStackTrace();
		}catch(IOException ioEx) {
			ioEx.printStackTrace();
		}finally {
			try {
				if(oos!=null) {
					oos.close();
				}
				if(fos!=null) {
					fos.close();
			}
				 }catch(IOException ioEx) {
					 
			       ioEx.printStackTrace();
		}
		}
	}

}
