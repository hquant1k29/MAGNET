public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    String output = "";
		
    Counter<String> wordsMultiset = new Counter<>();
		
    String [] words = "AAABBBBCC".split ("");
		
    for (String word : words)  {
		
        wordsMultiset.increment(word);
			
    
		}
    for (Entry<String, Integer> entry : wordsMultiset.entrySet())  {
		
       output += entry.getValue() + "" + entry.getKey();
			
    
		}
    System.out.println (output);
		

	}


}