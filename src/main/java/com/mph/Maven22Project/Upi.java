package com.mph.Maven22Project;

public class Upi implements Payment {

	@Override
	public void pay(double amount) {
//		if(Payment.validateAmount(amount)) {
//			System.out.println("Amount paid "+amount+" using UPI");
//			generateReceipt(amount);
//		}
//		else {
//			System.out.println("payment failed,Invalid amount");
//		}
		
	}
	@Override
	public void generateReceipt(double amount) {
		// TODO Auto-generated method stub
		System.out.println("Payment Option : UPI");
		Payment.super.generateReceipt(amount);
	}

}
