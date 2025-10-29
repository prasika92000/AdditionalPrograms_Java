import java.util.HashMap;

public class CharOccurences {
    public static void main(String[] args) {
        String str = "aabbbccab";

        HashMap<Character,Integer> newMap = new HashMap<>();

        for(int i=0;i< str.length();i++){
            char ch = str.charAt(i);
            if (newMap.containsKey(ch)) {    //if contains
                int count = newMap.get(ch);
                count++;
                newMap.replace(ch, count);
            }else{ //if not contains
                 newMap.put(ch, 1);
            }
        }
        for (Character key : newMap.keySet()) {
            System.out.print(key+""+newMap.get(key));
            
        }
    }
}
