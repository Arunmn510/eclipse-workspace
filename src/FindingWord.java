import java.util.*;
import java.util.stream.Collectors;

public class FindingWord {

    public static void main(String[] args) {


        String word = "My name is Arun and Iam from Tumukuru";

        Set<String> set = Arrays.stream(word.split(" ")).filter(n -> n.length() < 3).collect(Collectors.toSet());

        System.out.println(set);

        String s = "My name is Arun and Iam from Tumukuru";
        String[] splits = s.split(" ");
        String result = " ";

        for (String words : splits) {

            if (words.length() == 3) {

                result = words;

            }

        }
        System.out.println(result);
        System.out.println("  ");



        String letter = "My name is Arun and is Iam from Tumukuru";
        String[] wordss = letter.split(" ");

        Map<String, Integer> map = new HashMap<>();

        for (String ss : wordss) {

            if (map.containsKey(ss)) {

                int count = map.put(ss, map.get(ss) + 1);
            } else {
                map.put(ss, 1);
            }

        }

        System.out.println(map);


    }
}

//["My name is Arun and Iam from Tumukuru"

// ["is" "and" "Iam"]