public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String str = "abcdabghplhhnfl".toLowerCase();
		
    Map<Character, Integer> charsMap = new HashMap<>();
		    for (int i = 0;
		 i < str.length();
		 i++)  {
		
        char c = str.charAt(i);
			
        charsMap.put(c, charsMap.getOrDefault(c, 0) + 1);
			
    
		}    charsMap.forEach((character, count) ->  {
		
        if (count > 1)
            System.out.println("'" + character + "' comes " + count + " times.");
			
    
		});
		

	}


}