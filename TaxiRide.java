package Operatorsexamples;

import java.util.Scanner;

public class TaxiRide {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter the distance");
		int k=sc.nextInt();
		double fare=((k<=2)?(25*2):(k<10)?(50+(k-2)*15):(50+(8*15)+(k-10)*10));
		fare=(k>20)?fare*0.95:fare;
		System.out.println(fare);
		sc.close();
	}

}
