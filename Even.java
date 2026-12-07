import java.io.*;
import java.util.*;

class evenodd {
	
	//no parameter, no return type
	
	public void sample1() {
		int num = 10;
		
		if(num % 2 == 0) {
			System.out.println("Even");
		} else {
			System.out.println("Odd");
		}
	}

	//with parameter, no return type
	
	public void sample2(int num) {
		
		if(num % 2 == 0) {
			System.out.println("Even");
		} else {
			System.out.println("Odd");
		}
	}

	//with parameter , with return type

	public String sample3(int num) {
		if(num % 2 == 0) {
			return "Even";
		} else {	
			return "Odd";
		}
	}

	//no parameter, with return type

	public String sample4() {
		int num = 20;
		if(num % 2 == 0) {
			return "Even";
		} else {
			return "Odd";
		}
	}
}

class Even {
	public static void main(String[] args) {
		evenodd e1 = new evenodd();
		evenodd e2 = new evenodd();
		evenodd e3 = new evenodd();
		evenodd e4 = new evenodd();

		e1.sample1(); //sample1
		
		e2.sample2(7); //sample2

		String result1 = e3.sample3(8);
		System.out.println(result1); //sample3

		String result2 = e4.sample4();
		System.out.println(result2); //sample4
	}
}
