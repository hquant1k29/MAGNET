public class GPTCloneBench  {

 public static String numLetters (String s)  {
	
    Map<Character, Integer> count = new HashMap<>();
		
    for (char c : s.toCharArray()) count.put(c, count.getOrDefault(c, 0) + 1);
		
    StringBuilder ans = new StringBuilder();
		
    count.entrySet().forEach(entry -> 
         {
		ans.append(entry.getValue()).append(entry.getKey());
		});
		
    return ans.toString();
		

	}


}