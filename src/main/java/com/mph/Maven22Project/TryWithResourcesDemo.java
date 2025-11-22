package com.mph.Maven22Project;

public class TryWithResourcesDemo implements AutoCloseable {

	@Override
	public void close() throws Exception {
		System.out.println("resource closed successfully");
		
	}
	
	

}
