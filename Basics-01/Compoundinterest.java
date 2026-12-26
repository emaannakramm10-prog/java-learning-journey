
import java.util.Scanner;
public class Compoundinterest {
    public static void  main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int option;
        double   principal,interest_rate,total,semi,years,power,times,interest;
System.out.println("------------------------------------------------------------");
System.out.println("\t\tCompound Interest Calculator ");
System.out.println("------------------------------------------------------------");
System.out.println("Enter the amount borrowed/invested: ");
        principal = scanner.nextDouble();
System.out.println("Enter interest rate: ");
interest_rate = scanner.nextDouble();
System.out.println("Interst will go on for how many years?: ");
years = scanner.nextDouble();
System.out.println("INterest will compound\n1.Monthly\n2.Quaterly\n3.Yearly");
option = scanner.nextInt();
switch (option) {
    case 1:
        power=(double)12*years;
        times=12.0;
        break;
    case 2:
        power=(double)4*years;
        times=4.0;
        break;
        case 3:
             power=(double)years*1;
            times=1.0;
            break;

    default:
        System.out.println("You can't enter anything other than 1, 2, 3. ");
        return ;
        //return breaks main().break; breaks switch
}

semi = (1+(interest_rate/100/times));
total = principal*(Math.pow(semi, power));
interest= total - principal;
System.out.printf("You'll have %,.3f$ after %,.1f YEARS\nInterest: %,.1f ",total,years,interest);
    }
}