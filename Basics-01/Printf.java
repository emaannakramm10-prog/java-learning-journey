public class Printf {
    // %[flags][width][.precision][specifier-character]
  
  //[flags]
  // + = Outputs a plus. 
  // , = Comma grouping separator 
  // ( = -ive numbers aree enclosed in ()
//Space = display a minus if negative, space if positive. 

    public static void main(String[] args){
        String name="emaan";
        int age=18;
        char firstLetter='D';
        float cgpa = 9.23f;
        boolean isAdult = true;

        System.out.printf("Hi %s, How are you?\nI have heard you are %d\n",name,age);//d for int
        System.out.printf(" Your cgpa is: %.2f and its astonishing🤯.\n",cgpa);//f for double & float
System.out.printf(" Its %b you are an adult\n",isAdult);
System.out.printf("First letter of you name is %c and that of mine too!.\n",firstLetter);

    }
}
