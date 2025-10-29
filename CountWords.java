import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CountWords {
    public static void main(String[] args) {
        String sentence="I have two Apples in my hand";
        String[] parts = sentence.split("\\s+"); // handles one or more spaces
        System.out.println(parts);

        List<String> list= new ArrayList<>();
        for (String val : parts) {
            list.add(val);
        }
        System.out.println("Words in the sentence: " + list);

        System.out.println("Count of words: " + list.size());

        /* Collections.reverse(list);  // reverse the sentence
        System.out.println("Reversed sentence: " + String.join(" ", list)); */
    }
}
