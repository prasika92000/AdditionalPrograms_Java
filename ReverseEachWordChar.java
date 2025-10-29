public class ReverseEachWordChar {
    public static void main(String[] args) {
        //Input - Welcome to apni coding     output - emocleW ot inpa gnidoc

        String sentence = "Welcome to apni coding";
        System.out.println(reversedWordChar(sentence));
    }

    public static String reversedWordChar(String sentence){
        String[] splitwords = sentence.split("\\s+");
        String result = "";
        
         for (int i = 0; i < splitwords.length; i++) {   // loop through each word
            String word = splitwords[i];
            String reversed = "";

            // reverse each word manually
            for (int j = word.length() - 1; j >= 0; j--) {
                reversed = reversed + word.charAt(j);
            }
             System.out.println("first loop - " + word);
           System.out.println("second loop - " + reversed);

            // add to result (with space if not last word)
            if (i == splitwords.length - 1)
                result = result + reversed;
            else
                result = result + reversed + " ";
        }
          
        return result;
    }
   
}
