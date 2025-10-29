import java.util.Arrays;

public class Anagram {
    public static void main(String[] args) {
        String s1= "lIsteN bOx";
        System.out.println("length of s1 : " + s1.length());
        String s2= "SilENT Xob";
        System.out.println("length of s2 : " + s2.length());


         if (isAnagram(s1, s2)) {
            System.out.println(s1 + " and " + s2 + " are anagrams.");
        } else {
            System.out.println(s1 + " and " + s2 + " are not anagrams.");
        }
    }

        public static boolean isAnagram(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return false;    //lenth not same
        }
        s1= s1.toLowerCase().replaceAll(" ", " ");    //s1 = s1.toLowerCase().replaceAll("\\s+", "");replace one or more spaces with empty space
        System.out.println(s1);
        s2=s2.toLowerCase().replaceAll(" ", " ");
        System.out.println(s2);

//length same
        char[] arr1 = s1.toCharArray();  // convert string to character array use method toCharArray()
        char[] arr2 = s2.toCharArray();

        Arrays.sort(arr1); //using default sorting method and this sort() method only accpet character array so fo that purpose we have to convert our string to character array by using toCharArray()
        Arrays.sort(arr2);

        return Arrays.equals(arr1, arr2); // compare sorted arrays
    }
}
