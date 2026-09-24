public class StringHashcode {
    public static void main(String[] args) {

        String s1 = new String("arun");
        String s2 = new String("arun");

        System.out.println(s1.equals(s2));  // true
        System.out.println(s1.hashCode() == s2.hashCode()); // true
        System.out.println();



    }
}
