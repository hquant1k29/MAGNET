public class GPTCloneBench  {

 public static int[] MaxNumber(String[] arr)  {
	
    java.util.Map<String, Integer> map = new java.util.HashMap<>();
		
    for (String s: arr)  {
		
        map.put(s, map.getOrDefault(s, 0) + 1);
			
    
		}
    return map.values().stream().mapToInt(i -> i).toArray();
		

	}


}