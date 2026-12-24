public class Main{
    public  static void main(String[] args){
        //primitive data type
        int e=49034354;
        System.out.println(e);
        long n=4903435422L;
        System.out.println(n);
        float a=0.232F;
        System.out.println(a);
        boolean isTrue = false;
        System.out.println(isTrue);
        //non-primitive daata type
        String name ="Emaan Akram";
        System.out.print("hi, my name is " +name+", I'm a student.\n");//ln==\n
        String friend = new String("Noor");
        System.out.println(friend);
        //they have special function 
        System.out.println(name.length());
        System.out.println(friend.charAt(0));
        System.out.println(name.replace('n', 'a'));//changges in duplicate only.string ummutable
        System.out.println(name.substring(0,5));
        int[] marks = new int[3];
        marks[0]=99;
        marks[1]=98;
        marks[2]=97;
        System.out.println("My marks are "+ marks[0]);

    }
}