import java.util.Scanner;

public class All {
	 Scanner sc = new Scanner(System.in); 
	//Write a method that returns the square of a number.
	public void sqare() {
		  System.out.print("Enter Number For Square: ");
		int num1 = sc.nextInt();
		System.out.println(num1*num1);
	}
	
	//Write a method that returns the cube of a number.
	public void cube() {
		System.out.println("Enter Number for Cube:");
		int num2=sc.nextInt();
		System.out.println(num2*num2*num2);
	}
	
	//Write a method that returns the sum of two numbers.
	public void sum() {
		System.out.println("Enter Number for Sum:");
		int num3=sc.nextInt();
		int num4=sc.nextInt();
		System.out.println(num3+num4);
	}
	
	//Write a method that returns the greatest of three numbers
	public void gretNumber() {
		System.out.println("Enter Three Numbers to check greatest number");
		int num5=sc.nextInt();
		int num6=sc.nextInt();
		int num7=sc.nextInt();
		if(num5>num7&& num5>6) {
			System.out.println("This number is Big"+num5);
		}else if(num6>num7) {
			System.out.println("This Number is Big"+num6);
		}else {
			System.out.println(+num7);
		}
	}
	
	//Write a method that returns true if a number is even, else false.
	public void trueAndfalse() {
		System.out.println("Enter a Number for check its True or false");
		int num8=sc.nextInt();
		if(num8%2==0)
		{
			System.out.println("This number is true");
		}else {
			System.out.println("This number is false");
		}
	}
	
	//Write a method that returns the factorial of a number.
	public void factorial() {
		
	}
//	Write a method that returns the reverse of a number.
	public void reverse() {
	}
//	Write a method that returns whether a number is prime or not.
	public void primeNumber() {
	}
//	Write a method that returns the count of digits in a number.
	public void countDigits() {
	}

}

