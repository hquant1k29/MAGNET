public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String output = "";
		
    Multiset < String > wordsMultiset = LinkedHashMultiset.create(Arrays.asList("AAABBBBCC".split("")));
		
    for (Entry < string > string : wordsMultiset.entrySet ())  {
		
        if (! string.getElement ().isEmpty ()) output += String.format("%s%s", string.getCount(), string.getElement());
			
    
		}
    System.out.println (output);
		

	}


}