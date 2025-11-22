package com.mph.Maven22Project;

public class Main {

	public static void main(String[] args) {
//		Creditcard cc=new Creditcard();
//		cc.pay(4500);
//		
//		Upi upi=new Upi();
//		upi.pay(50);
		
		Payment payment=(amount)->{
			if(Payment.validateAmount(amount)) {
				System.out.println("Amount paid "+amount+" using creditcard");
				
			}
			else {
				System.out.println("payment failed,Invalid amount");
			}
		};
		payment.pay(5000);
		
		Payment payment1=(amount)->{
			if(Payment.validateAmount(amount)) {
				System.out.println("Amount paid "+amount+" using UPI");
			
			}
			else {
				System.out.println("payment failed,Invalid amount");
			}
		};
		payment1.pay(8000);

	}

}
