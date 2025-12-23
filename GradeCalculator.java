import java.util.*;

class GradeCalculator{
	public static void main(String args[]){
		System.out.println("----------------------------------------------------------------------");
		System.out.println("\t\t\tSTUDENT GRADE CALCULATOR");
		System.out.println("----------------------------------------------------------------------");

		Scanner s = new Scanner(System.in);
		double total=0;
		int i=1;
		System.out.println("Enter the total number of subjects: ");
		int totalSub=s.nextInt();
		while(totalSub>0){
			System.out.println("Enter the Marks of Subject "+i+":");
			double marks=s.nextDouble();
			total+=marks;
			i++;
			totalSub--;
		}
		System.out.println("----------------------------------------------------------------------");
		System.out.println("_________________As per given data_________________ ");
		//TotalMarks
		System.out.println("Total marks = "+total+"/"+(i*100));
		double avg = total/(100*(i-1))*100;
		//Average
		System.out.println("Average : "+avg);
		//Grade
		if(avg>=85)
			System.out.println("Grade : A");
		else if(avg>=75)
			System.out.println("Grade : B");
		else if(avg>=65)
			System.out.println("Grade : C");
		else if(avg>=55)
			System.out.println("Grade : D");
		else if(avg>=35)
			System.out.println("Grade : E");
		else
			System.out.println("Grade : Fail");

		s.close();
	}

}