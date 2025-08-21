package Addimition;

public class Demo {
	public static void main(String[] args)
	{
		int a = 44;
		if(a%2 == 0) {
		System.out.println("It is even number");
		if(a%10==0) {
			System.out.println("The number is divisible by 10");
		}
		else {
			System.out.println("The number is not divisible by 10");	
		}
		}
		else {
		
			System.out.println("It is odd number");
		}
	}

}
