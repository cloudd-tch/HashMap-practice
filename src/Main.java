import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //1. create & put
        System.out.println("--PRACTICE 1--");
        HashMap<String, Integer> forStudent = new HashMap<>();
        forStudent.put("Aida", 85);
        forStudent.put("Azat", 92);
        forStudent.put("Dana", 77);
        System.out.println(forStudent);
        System.out.println(forStudent.size());

        //2. Get & ContainsKey * * *
        System.out.println("--PRACTICE 2--");
        if(forStudent.containsKey("Aida")) {
            System.out.println("found Aida's score: " + forStudent.get("Aida"));
        } else {
            System.out.println("not found Aida's score");
        } if(forStudent.containsKey("Mira")) {
            System.out.println("found Mira's score: " + forStudent.get("Mira"));
        } else {
            System.out.println("not found Mira's score");
        }

        //3. update existing value
        System.out.println("--PRACTICE 3--");
        Integer oldScore = forStudent.put("Dana", 80);
        System.out.println(oldScore);
        System.out.println(forStudent);

        //4. remove by key
        System.out.println("--PRACTICE 4--");
        forStudent.remove("Azat");
        forStudent.remove("Mira");
        System.out.println(forStudent);

        //5. isEmpty & clear
        System.out.println("--PRACTICE 5--");
        System.out.println("The map is empty: " + forStudent.isEmpty());
        forStudent.clear();
        System.out.println("The map: " + forStudent);
        forStudent.put("Aida", 85);
        forStudent.put("Azat", 92);
        forStudent.put("Dana", 80);

        //6. getOrDefault
        System.out.println("--PRACTICE 6--");
        if(forStudent.getOrDefault("Mira", -1) == -1)
            System.out.println("not found Mira's score");
        else
            System.out.println("found Mira's score: " + forStudent.get("Mira"));
        if(forStudent.getOrDefault("Azat", -1) == -1)
            System.out.println("not found");
        else
            System.out.println("found Azat's score: " + forStudent.get("Azat"));
        if(forStudent.getOrDefault("Dariia", -1) == -1)
            System.out.println("not found Dariia's score");
        else
            System.out.println("found Dariia's score: " + forStudent.get("Dariia"));

        //7. putIfAbsent
        System.out.println("--PRACTICE 7--");
        System.out.println(forStudent);
        forStudent.putIfAbsent("Aida", 90);
        forStudent.putIfAbsent("Mira", 88);
        System.out.println(forStudent);

        //8. replace
        System.out.println("--PRACTICE 8--");
        forStudent.replace("Aida", 85, 86);
        forStudent.replace("Aida", 91);
        forStudent.replace("Dariia", 80);
        System.out.println(forStudent);

        //9. Iterate over keys, values, entries
        System.out.println("--PRACTICE 9--");
        System.out.println(forStudent.keySet());
        System.out.println(forStudent.values());
        for(Map.Entry<String, Integer> entry : forStudent.entrySet()) {
            String name = entry.getKey();
            int score = entry.getValue();
            System.out.println("Key: " + name + "Value: " + score);
        }

        //10. Count how many have score >= 80
        System.out.println("--PRACTICE 10--");
        int g = 0;
        for(int score : forStudent.values()) {
            if(score >= 80)
                g++;
        } System.out.println(g + " students have 80 and higher scores.");
        //Mira was added in practice 7, Dana's score was updated to 80 in practice 3 and stayed the same

        //11. find max score and who has it
        System.out.println("--PRACTICE 11--");
        int max = 0;
        String top = "";
        for(Map.Entry<String, Integer> entry : forStudent.entrySet()) {
            if(entry.getValue() > max) {
                max = entry.getValue();
                top = entry.getKey();
            }
        } System.out.println(top + " has the highest score: " + max);

        //12. word frequency counter
        System.out.println("--PRACTICE 12--");
        String ss = "Java is fun and Java is powerful and fun";
        String[] words = ss.toLowerCase().split(" ");
        List<String> list = new ArrayList<>(Arrays.asList(words));
        HashMap<String, Integer> sss = new HashMap<>();
        for(int i = 0; i < list.size(); i++) {
            int val = sss.getOrDefault(list.get(i), 0);
            sss.put(list.get(i), val+1);
        } System.out.println(sss);
        
        //13. character frequency(letters only) ***
        System.out.println("--PRACTICE 13--");
        String jj = "Mississippi";
        HashMap<Character, Integer> jjs = new HashMap<>();
        for(char c : jj.toCharArray()) {
            int val = jjs.getOrDefault(c, 0);
            jjs.put(c, val+1);
        }
        int w = 0;
        Character u = null;
        for(Map.Entry<Character, Integer> entry : jjs.entrySet()) {
            if(entry.getValue() > w) {
                w = entry.getValue();
                u = entry.getKey();
            }
        } System.out.println(u + " appears the most: " + w + " times");

        //14. group words by length
        System.out.println("--PRACTICE 14--");
        String[] wOrds = {"hi", "books", "java", "sun", "loop", "map"};
        HashMap<Integer, List<String>> map = new HashMap<>();
        for(String word : wOrds) {
            int length = word.length();
            map.computeIfAbsent(length, k -> new ArrayList<>()).add(word);
        } System.out.println(map);

        //15. first non-repeating character
        System.out.println("--PRACTICE 15--");
        String string = "attack";
        HashMap<Character, Integer> well = new HashMap<>();
        boolean found = false;
        for(char c : string.toCharArray()) {
            int val = well.getOrDefault(c, 0);
            well.put(c, val+1);
        } for(Map.Entry<Character, Integer> entry : well.entrySet()) {
            if(entry.getValue() == 1) {
              System.out.print(entry.getKey() + " - the first character which appears once");
              found = true;
              break;
            }
        } if(!found) {
            System.out.println("None of the characters appear once.");
        }

        //16. two-sum (index map)
        System.out.println("--PRACTICE 16--");
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        HashMap<Integer, Integer> map2 = new HashMap<>();
        for(int i = 0; i < nums.length; i++) {
            int c = target - nums[i];
            if(map2.containsKey(c)) {
                System.out.println("indices: " + map2.get(c) + ", " + i);
            } map2.put(nums[i], i);
        }

        //17. detect duplicates with map
        System.out.println("--PRACTICE 17--");
        String[] fruits = {"apple", "banana", "apple", "orange", "banana", "kiwi"};
        HashMap<String, Integer> fruits1 = new HashMap<>();
        for(String fruit : fruits) {
            int val = fruits1.getOrDefault(fruit, 0);
            fruits1.put(fruit, val+1);
        }
        int freq2 = 0;
        ArrayList<Object> freq22 = new ArrayList<>();
        int freq1 = 0;
        ArrayList<Object> freq11 = new ArrayList<>();
        for(Map.Entry<String, Integer> entry : fruits1.entrySet()) {
            if (entry.getValue() > 1) {
                freq2 = entry.getValue();
                freq22.add(entry.getKey());
            }
            else {
                freq1 = entry.getValue();
                freq11.add(entry.getKey());
            }
        } System.out.println("Unique items: " + freq11 + " appear " + freq1 + " time.");
        System.out.println("Duplicated items: " + freq22 + " appear " + freq2 + " times.");

        //18. equals & order-insensitivity
        System.out.println("--PRACTICE 18--");
        HashMap<String, Integer> map11 = new HashMap<>();
        map11.put("apple", 1);
        map11.put("banana", 2);
        map11.put("pear", 3);
        HashMap<String, Integer> map22 = new HashMap<>();
        map22.put("banana", 2);
        map22.put("pear", 3);
        map22.put("apple", 1);
        System.out.println(map11.equals(map22));
        System.out.println(map11.hashCode() + map22.hashCode());

        //19.remove entries conditionally
        System.out.println("--PRACTICE 19--");
        forStudent.put("Aliya", 55);
        System.out.println(forStudent);
        Iterator<Map.Entry<String, Integer>> it = forStudent.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            if(entry.getValue() < 60) {
                it.remove();
            }
        } System.out.println(forStudent);

        //20. merge scores
        System.out.println("--PRACTICE 20--");
        HashMap<String, Integer> scores1 = new HashMap<>();
        scores1.put("Aida", 40);
        scores1.put("Azat", 35);
        scores1.put("Dana", 55);
        HashMap<String, Integer> scores2 = new HashMap<>();
        scores2.put("Azat", 10);
        scores2.put("Dana", 5);
        scores2.put("Mira", 45);
        for(Map.Entry<String, Integer> entry : scores2.entrySet()) {
            String name = entry.getKey();
            Integer val = entry.getValue();
            scores1.merge(name, val, Integer::sum);
        } System.out.println(scores1);

        //21. invert a map (handing collisions)
        System.out.println("--PRACTICE 21--");
        HashMap<Integer, List<String>> inverted = new HashMap<>();
        for(Map.Entry<String, Integer> entry : forStudent.entrySet()) {
            String name = entry.getKey();
            Integer score = entry.getValue();
            inverted.computeIfAbsent(score, k -> new ArrayList<>()).add(name);
        } System.out.println(inverted);

        //22. top-k frequent words
        System.out.println("--PRACTICE 22--");
        List<Map.Entry<String, Integer>> gok = new ArrayList<>(fruits1.entrySet());
        gok.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));
        System.out.println("Top 1: " + gok.get(0));
        System.out.println("Top 2: " + gok.get(1));
    }
}