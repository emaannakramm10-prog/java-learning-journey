import java.util.Scanner;//accepts user input
public class Input{ 
public static void main(String[] args){

Scanner scanner = new Scanner(System.in);

System.out.print("Enter your age: ");
int age = scanner.nextInt();//help displaying integer
scanner.nextLine();//after int & double string cannot 
//be directly inputed, buse scanner{assign nothing) 
System.out.println("Enter your name: ");
String name = scanner.nextLine();//nextLine reads entire line including spaces

System.out.println("Enter your gpa: ");
double gpa = scanner.nextDouble();

System.out.println("Are you enrolled: (T/F)");
Boolean isEnrolled = scanner.nextBoolean();

System.out.println("Name: "+name);
System.out.println("Your age is: " +age);
System.out.println("Your gpa is: "+gpa);
System.out.println("Enrolled: "+isEnrolled);

//grade.next();//doesnt reeds spaces
scanner.close();//good practice to close 
}
}