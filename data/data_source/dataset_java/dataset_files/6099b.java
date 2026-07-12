public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner stdin = new Scanner (System.in);
		
    String [] wordArray = new String [10000];
		
    int numWords = 0;
		
    while (stdin.hasNextLine ())  {
		
        String s = stdin.nextLine ();
			
        HashMap < String, Integer > noDuplicated = new HashMap < String, Integer > ();
			
        String [] words = s.replaceAll ("[^a-zA-Z ]", "").toLowerCase ().split ("\\s+");
			
        for (int i = 0;
			
        i < words.length;
			 i ++)  {
			
            noDuplicated.put (words [i], 0);
				
        
			}
        for (Map.Entry < String, Integer > entry: noDuplicated.entrySet ())  {
			
            int count = 0;
				
            for (int i = 0;
				
            i < words.length;
				 i ++)  {
				
                if (entry.getKey ().equals (words [i])) count ++;
					
            
				}
            System.out.println ("word count: " + words [i] + " " + count);
				
        
			}
        
    
		}

	}


}