public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String output = "";
		
    Multiset<String> wordsMultiset = EnumMultiset.create(Arrays.asList("AAABBBBCC".split("")), String.class);
		
    for (String string : wordsMultiset.elementSet())  {
		
    	output += !string.isEmpty() ? wordsMultiset.count(string) + string : "";
			
    
		}
    System.out.println (output);
		

	}


}