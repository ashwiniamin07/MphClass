package com.mph.Maven22Project;

public class TestResource {

	public static void main(String args) throws Exception{
		TryWithResourcesDemo demo=new TryWithResourcesDemo();
		DemoOnFileNotFound dof=new DemoOnFileNotFound();
		try (demo;dof){
			System.out.println("using demo resource");
		}
		
	}
}
