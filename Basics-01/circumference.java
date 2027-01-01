/*Find the area and circumference
of a circle using Math.PI. */
import java.util.Scanner;
public class circumference {
    public static void main(String[] args){
 
   Scanner scanner = new Scanner(System.in);
    double radia,area,circumpherence;
        System.out.println("Enter radius:");
        radia = scanner.nextDouble();
    circumpherence=radia*2.0*Math.PI;
    area = Math.PI * Math.pow(radia, 2);
    System.out.printf("Area: %.2f\n",area);
        System.out.printf("circumpherence: %.2f\\n",circumpherence );
}
}
