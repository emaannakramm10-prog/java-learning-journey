import java.util.Scanner;
public class Time_cnversion {
    /* Converts total seconds into hours,
 minutes, and seconds. */
         public static void  main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int seconds;
 System.out.println("------------------------------------------------------------");
System.out.println("    ╰(*°▽°*)╯╰(*°▽°*)╯|Time Teller|╰(*°▽°*)╯╰(*°▽°*)╯");
System.out.println("------------------------------------------------------------");
System.out.println("Enter the seconds of your screeen time: ");
    seconds = scanner.nextInt();
    int hour = seconds/3600;//how many groups of 3600 in given seconds
    int dup = seconds%3600;//seconds remaining after no. of groups of 3600 created
    int minutes = dup/60;//minutes from remaining seconds
    int sec= dup%60;//seconds left after those minutes 
System.out.printf("Your spend %d hours, %d minutes and %d seconds of your life doomscrolling(┬┬><┬┬)",hour,minutes,sec);
  }
}

