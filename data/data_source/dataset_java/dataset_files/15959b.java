public class GPTCloneBench  {

 public static void main (String [] args)  {
	 
    String output = "";
		
    Map<String, Integer> wordsCountMap = new TreeMap<>();
		
    
    String [] words = "AAABBBBCC".split ("");
		
    for (String word : words)  {
		
        Integer currentCount = wordsCountMap.get(word);
			
        
        wordsCountMap.put(word, (currentCount == null) ? 1 : currentCount + 1);
			
    
		}
    for (Map.Entry<String, Integer> entry : wordsCountMap.entrySet())  {
		
        output += entry.getValue() + "" + entry.getKey();
			
    
		}
    System.out.println (output);
		

	}


}