import java.util.Scanner;//accepts user input
public class Input{ 
public static void main(String[] args){
Scanner scanner = new Scanner(System.in);
System.out.println("Enter your name: ");
String name = scanner.nextLine();//nextLine reads entire line including spaces

System.out.print("Enter your age: ");
Scanner first = new Scanner(System.in);
int age = first.nextInt();//help displaying integer
System.out.println("Hi, "+name);
System.out.println("Your age is: " +age);
//grade.next();//doesnt reeds spaces
}
}
