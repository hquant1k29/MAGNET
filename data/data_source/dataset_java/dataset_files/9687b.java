public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String output = "";
		
    List < String > wordsList = new ArrayList <> ();
		
    String [] words = "AAABBBBCC".split ("");
		
    wordsList.addAll (Arrays.asList (words));
		
    Map < String , Integer > wordsMap = new HashMap <> ();
		
    for (String s : wordsList)  {
		
        if (wordsMap.containsKey (s)) wordsMap.put (s , wordsMap.get (s) + 1);
			 
        else wordsMap.put (s , 1);
			
    
		}
    for (Map.Entry < String , Integer > string : wordsMap.entrySet ())  {
		
        if (! string.getKey ().isEmpty ()) output += string.getValue () + "" + string.getKey ();
			
    
		}
    System.out.println (output);
		

	}


}