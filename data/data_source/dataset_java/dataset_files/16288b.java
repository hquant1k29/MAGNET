public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Map<Character, Integer> map = new HashMap<Character, Integer>();
		
    String name = "AnuvratAnuvra";
		
    for (char c : name.toCharArray())  {
		
        map.merge(c, 1, Integer::sum);
			
    
		}
    for(Map.Entry<Character, Integer> entry : map.entrySet())
        if (entry.getValue() > 1)
            System.out.println(entry.getKey() + ": " + entry.getValue());
		

	}


}