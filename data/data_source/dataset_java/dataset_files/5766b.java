public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String output = "";
		
    Set < String > wordsSet = new HashSet < String > ();
		
    String [] words = "AAABBBBCC".split ("");
		
    wordsSet.addAll (Arrays.asList (words));
		
    for (String string : wordsSet)  {
		
        if (! string.isEmpty ()) 
            output += Collections.frequency(wordsSet, string) + "" + string;
			
    
		}
    System.out.println (output);
		

	}


}