public class GPTCloneBench  {

  public static void main (String [] args)  {
	
    String output = "";
		
    TreeMultimap<String, Integer> wordsMultiset = TreeMultimap.create();
		
    String [] words = "AAABBBBCC".split ("");
		
    wordsMultiset.putAll (Arrays.asList (words));
		
    for (Entry < String > string : wordsMultiset.entrySet ())  {
		
        if (! string.getElement ().isEmpty ()) output += string.getCount () + "" + string.getElement ();
			
    
		}
    System.out.println (output);
		

	}


}