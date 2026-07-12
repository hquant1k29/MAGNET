public class GPTCloneBench  {

public static void CountbyChar (String s)  {
	
    ConcurrentMap<Character, Integer> letterCountMap = new ConcurrentHashMap<>();
		
    s.chars().forEachOrdered(c -> letterCountMap.merge((char) c, 1, Integer::sum));
		
    letterCountMap.forEach((key,value) -> System.out.println(value + "( for" + key + " )"));
		

	}


}