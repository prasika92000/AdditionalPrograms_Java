public class ReverseWordsOfSentence {
    public static void main(String[] args) {
        
        String sentence="Welcome to Youtube";
        System.out.println(reverseSentence(sentence));
        System.out.println(reverseSentenceNew(sentence));
        
    }
     public static String reverseSentence(String sentence){
        String[] parts1 = sentence.split("\\s+"); // handles one or more spaces
        String result1 = " ";
        for(int i=parts1.length-1;i>=0;i--){
              if (i == 0) {    //if last word then no need to add the space {i.e youtube}
                result1 = result1 + parts1[i];
              }else{ //if not last word then have to add the space {i.e welcome}
                result1 = result1 + parts1[i] + " ";
              }
        }
        return result1;
    } 



     public static String reverseSentenceNew(String sentence) {
        String[] parts = sentence.split("\\s+"); 
        String result = "";

        // loop backwards to reverse word order
        for (int i = parts.length - 1; i >= 0; i--) {
            String word = parts[i];
            String reversedWord = "";

            for (int j = word.length() - 1; j >= 0; j--) {        // reverse each word manually
                reversedWord = reversedWord + word.charAt(j);
            }
            System.out.println("first for loop : " +word);
             System.out.println("sec for loop : " +reversedWord);

            if (i == 0) {
                result = result + reversedWord; // last word → no space
            } else {
                result = result + reversedWord + " ";
            }
            
        }
        System.out.println("FINAL OUTPUT  ---->> " + result);
        return result;
    }
}
