import java.util.HashMap;
import java.util.Map;

public class CountVowels {
    public static void main(String[] args) {
        String s ="hello world one  three";
        Map<String,Integer> count = countVowels(s);
        System.out.println(count);
    }

    public static Map<String,Integer> countVowels(String s){
        int countVowels = 0;
        int countConsonants = 0;
        s = s.toLowerCase().replaceAll(" ", "");
        System.out.println("ignoring blankspaces ::: " +s);
       // s=s.toLowerCase(); //for converting Uppercase string to lowercase and if string is in combination of both i.e hElLo then use this 
        Map<String,Integer> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            if (s.charAt(i) == 'a' || s.charAt(i) == 'i' || s.charAt(i) == 'e' || s.charAt(i) == 'o' || s.charAt(i) == 'u') {
                countVowels++;
                map.put("vowels",countVowels);
            }else{
                countConsonants++;
                map.put("consonants", countConsonants);
            }
        }
        return map;
    }

}
