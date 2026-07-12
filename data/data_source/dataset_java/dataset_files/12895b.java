public class GPTCloneBench  {

public static void main(String[] args)  {
	
    char[] chars = "aaabbbbbaccc".toCharArray();
		
    java.util.Map<Character, Integer> frequencyMap = new java.util.HashMap<>();
		
    for (char c : chars)  {
		
        if (frequencyMap.containsKey(c))  {
			
            frequencyMap.put(c, frequencyMap.get(c) + 1);
				
        
			} else  {
			
            frequencyMap.put(c, 1);
				
        
			}
    
		}
    StringBuilder sb = new StringBuilder();
		
    frequencyMap.forEach((key, value) -> sb.append(key).append(value));
		
    System.out.println(sb);
		

	}


}