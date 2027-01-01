public class CommandLineAgr {
public static void main(String[] args){
     if(args.length == 0){
        System.out.println("enter a number please(*/ω＼*)");
        return ;//breaks program and moves to main()
     }
          else{
        int number = Integer.parseInt(args[0]);
        for(int i=0;i<11;i++){
            System.out.println(i*number);
     }
}
}}