public class GPTCloneBench  {

public static void CountbyChar (String s)  {
	
    TreeMap<Character, Integer> letterCountMap = new TreeMap<>();
		
    for(Character c : s.toCharArray()) {
		
        int count = letterCountMap.getOrDefault(c, 0);
			
        letterCountMap.put(c, count + 1);
			
    
		}
    letterCountMap.entrySet().stream().forEach(entry -> System.out.println(entry.getValue() + "( for" + entry.getKey() + " )"));
		

	}


}