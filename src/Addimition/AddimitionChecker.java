package Addimition;

public class AddimitionChecker {

	public static void main(String[] args) {
		int maths = 58;
		int science = 38;
		int english = 68;
		int age = 18;
		
		int totalMarks = maths+science+english;
		
		if(age>=17) {
			if (maths>50 && science>50 && english>50)
			{
				if( totalMarks >= 160)
				{
					System.out.println("eligibal for addimition");
				}
				else {
					System.out.println("not eligibal due to  totalMarks<=160");
				}
			}
			else {
				System.out.println("not eligibal dcoz one of subject has marks less than 50");
				
			}
		}
		else
		{
			System.out.println("not eligibal for admission for age less than 17");
		}
	}
	
	
}
