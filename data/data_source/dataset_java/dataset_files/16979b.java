public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String s = "aaabbbbbaccc";
		
    Map<Character, Integer> counts = new HashMap<>();
		
    for (char c : s.toCharArray())  {
		
        counts.put(c, counts.getOrDefault(c, 0) + 1);
			
    
		}
    String result = counts.entrySet().stream()
            .map(e -> e.getKey() + "" + e.getValue())
            .collect(Collectors.joining());
		
    System.out.println(result);
		

	}


}