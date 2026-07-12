public class GPTCloneBench  {

 public static void countString (String str)  {
	
    Map<Character, Integer> cn = new HashMap<>();
		
    for(char ch : str.toCharArray())
        cn.put(ch, cn.getOrDefault(ch, 0) + 1);
		
    for(Map.Entry<Character, Integer> e : cn.entrySet())
        System.out.println("Number of Occurrence of '" + e.getKey() + "' is: " + e.getValue());
		

	}


}