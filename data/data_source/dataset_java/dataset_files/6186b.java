public class GPTCloneBench  {

 public static void main (String [] args) 
 {
	
    String output = "";
		
    Multiset <String> wordsMultiset = HashMultiset.create();
		
    String[] words = "AAABBBBCC".split("");
		
    for (String word : words)  {
		
        wordsMultiset.add(word);
			
    
		}
    for (String string : wordsMultiset.elementSet())  {
		
        if (!string.isEmpty())
            output += wordsMultiset.count(string) + "" + string;
			
    
		}
    System.out.println(output);
		

	}


}