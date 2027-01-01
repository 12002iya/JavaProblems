package basicproblem;

import java.util.*;

public class SortCharacter {
    static void main() {


        String s = "iyyappanan";

        char[] str = s.toCharArray();


        Map<Character, Integer> freq = new HashMap<>();

        for (char ch : str) {
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }

        List<Character>[] bucket = new List[s.length() + 1];

        for (char ch : freq.keySet()) {

            int value = freq.get(ch);

            if (bucket[value]==null){
                bucket[value]=new ArrayList<>();
            }
            bucket[value].add(ch);
        }
        System.out.println(Arrays.toString(bucket));

        System.out.println(bucket.length);

    }
}
