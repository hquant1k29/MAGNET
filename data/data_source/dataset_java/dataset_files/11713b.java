public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String name = "HouseOfCards";
		
    Map<Character, Integer> charCount = new LinkedHashMap<>();
		    name.chars().forEachOrdered(i -> charCount.put((char) i, charCount.getOrDefault((char) i, 0) + 1));
		
    
    charCount.forEach((k,v) ->  {
		
        if(v > 1)
            System.out.println(k + ": " + v);
			
    
		});
		

	}


}