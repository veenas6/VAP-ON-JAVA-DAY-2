import java.util.Scanner;
public class StudentInfo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter your Name: ");
		String name= sc.nextLine();
		
		System.out.print("Enter your Age: ");
		int age= sc.nextInt();
		
		System.out.print("Enter your Marks: ");
		double marks= sc.nextDouble();
		
		System.out.println("Name: "+name);
		System.out.println("Age: "+age);
		System.out.println("Marks: "+marks);
		
		sc.close();
		
	}

}
