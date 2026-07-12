public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String output = "";
		
    List < String > wordsList = new ArrayList<> ();
		
    String [] words = "AAABBBBCC".split ("");
		
    for (String w: words)  {
		
        wordsList.add (w);
			
    
		}
    Collections.sort (wordsList);
		
    String prev = wordsList.get (0);
		
    int count = 0;
		
    for (String w: wordsList)  {
		
        if (prev.equals (w))  {
			
            count++;
				
        
			}
        else  {
			
            output += count + "" + prev;
				
            count = 1;
				
            prev = w;
				
        
			}
    
		}
    output += count + "" + prev;
		
    System.out.println (output);
		

	}


}