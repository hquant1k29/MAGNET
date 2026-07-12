public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner stdin = new Scanner (System.in);
		
    String [] wordArray = new String [10000];
		
    int [] wordCount = new int [10000];
		
    int numWords = 0;
		
    while (stdin.hasNextLine ())  {
		
        String line = stdin.nextLine ();
			
        String [] words = line.replaceAll ("[^a-zA-Z ]", "").toLowerCase ().split ("\\s+");
			
        Set < String > noDuplicated = new HashSet < String > (Arrays.asList(words));
			        for (String word : noDuplicated)  {
			
            int count = 0;
				
            for (String w : words)  {
				
                if (word.equals (w)) count ++;
					
            
				}
            System.out.println ("word count: " + word + " " + count);
				
        
			}
    
		}

	}


}