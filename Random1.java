import java.util.Random;
public class Random1 {
    public  static void main(String[] args){
    Random random = new Random();
    boolean toss = random.nextBoolean();
     
    if(toss){
        System.out.println("HEAD");

    }
    else{
        System.out.println("TAIL");
    }
}
}