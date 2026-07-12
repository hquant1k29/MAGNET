public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String output = "";
		
    Multiset <String> wordsMultiset = ConcurrentHashMultiset.create ();
		
    wordsMultiset.addAll(Arrays.asList("AAABBBBCC".split("")));
		
    for (String string : wordsMultiset.elementSet ())  {
		
        if (! string.isEmpty()) output += wordsMultiset.count(string) + string;
			
    
		}
    System.out.println (output);
		

	}


}