public class GPTCloneBench  {

public static void main (String [] args)  {
	
    StringBuilder output = new StringBuilder();
		
    Multiset <String> wordsMultiset = TreeMultiset.create ();
		
    wordsMultiset.addAll(Arrays.asList("AAABBBBCC".split("")));
		
    for (Entry <String> string : wordsMultiset.entrySet ())  {
		
        if (! string.getElement().isEmpty()) output.append(string.getCount()).append(string.getElement());
			
    
		}
    System.out.println (output);
		

	}


}