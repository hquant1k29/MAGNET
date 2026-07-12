public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String name = "AnuvratAnuvrat";
		
    char [] chars = name.toCharArray ();
		
    SortedMap < Character, Integer > sortedMap = new TreeMap < > ();
		
    for (char c : chars)  {
		
        sortedMap.put (c, sortedMap.getOrDefault(c, 0) + 1);
			
    
		}
    sortedMap.entrySet().stream().filter(e -> e.getValue() > 1).forEach(e -> System.out.println(e.getKey()+ ":" +e.getValue()));
		

	}


}