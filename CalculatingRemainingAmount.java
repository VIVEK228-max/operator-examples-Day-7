package Operatorsexamples;

import java.util.Scanner;

public class CalculatingRemainingAmount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter purchase amount");
		double purchaseAmount = sc.nextDouble();
		double discount =(purchaseAmount > 100)?0.2:
										(purchaseAmount >= 50) ? 0.1:
																   0.0;
		double discountAmount = purchaseAmount*discount;
		
		double RemainingAmount=purchaseAmount-discountAmount;
		double percentDiscount=discount*100;
		System.out.println("Amount after applying"+percentDiscount+ "% discount"+RemainingAmount);
		System.out.println("Discount applied :" +discountAmount);
		sc.close();
	}

}
