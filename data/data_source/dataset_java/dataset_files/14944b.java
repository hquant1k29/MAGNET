public class GPTCloneBench  {

public static void CountbyChar (String s)  {
	
    final Map<Character, Integer> letterCountMap = s.chars()
        .boxed()
        .collect(Collectors.toMap(
            k -> Character.valueOf((char)k.intValue()),
            v -> 1,
            Integer::sum));
		
    letterCountMap.forEach((key,value) -> System.out.println(value + "( for" + key + " )"));
		

	}


}