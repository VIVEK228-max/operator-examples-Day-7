package Operatorsexamples;

import java.util.Scanner;

public class StudentGradeEvaluation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the marks");
		double Grade = sc.nextDouble();
		String Result =(Grade>=90)?"A":(Grade>=80)?"B":(Grade>=70)?"C":(Grade>=60)?"D":(Grade>=50)?"E":"F";
		System.out.println("student grade is" +Result);
		sc.close();
	}

}
