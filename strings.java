public class strings {
    public static void main(String[] args){
        String a = "hImzi";
        String b = "hiMzi";

        String c = new String("himzi");

        // System.out.println(a==b);
        // System.out.println(a==c);  // differnet memory locations.
        // System.out.println(b==c);


        //System.out.println(a.equals(c));   // to get the output true.

        System.out.println(a.length());

        System.out.println(a.equalsIgnoreCase(b));  // This ignoes the upper or lower cases.  also known as camel case.

        System.out.println(a.toUpperCase());

        System.out.println(a.contains("zi"));

        System.out.println(a.substring(1,4));  // we dont consider the ending index in the ouput.


    }
}
