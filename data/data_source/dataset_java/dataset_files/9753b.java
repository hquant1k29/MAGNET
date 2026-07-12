public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String output = "";
		
    Map < String, Integer > wordsMap = new HashMap<> ();
		
    String [] words = "AAABBBBCC".split ("");
		
    for (String word : words)  {
		
        if (wordsMap.containsKey (word))  {
			
            Integer count = wordsMap.get(word);
				
            wordsMap.put (word, count + 1);
				
        
			}
        else  {
			
            wordsMap.put (word, 1);
				
        
			}
    
		}
    for (Entry < String, Integer > entry : wordsMap.entrySet ())  {
		
        output += entry.getValue () + "" + entry.getKey ();
			
    
		}
    System.out.println (output);
		

	}


}