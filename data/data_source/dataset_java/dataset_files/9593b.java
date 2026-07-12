public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String output = "";
		
    Map < String , Integer > wordsMap = new HashMap <> ();
		
    String [] words = "AAABBBBCC".split ("");
		
    for (String s : words)  {
		
        if (wordsMap.containsKey (s)) wordsMap.put (s , wordsMap.get (s) + 1);
			 
        else wordsMap.put (s , 1);
			
    
		}
    for (Map.Entry < String , Integer > string : wordsMap.entrySet ())  {
		
        if (! string.getKey ().isEmpty ()) output += string.getValue () + "" + string.getKey ();
			
    
		}
    System.out.println (output);
		

	}


}