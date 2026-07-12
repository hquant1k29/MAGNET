public class GPTCloneBench  {

 public static void main (String [] args) throws IOException  {
	
    String phrase;
		
    BufferedReader br = new BufferedReader (new InputStreamReader (System.in));
		
    System.out.println ("Enter the Statement:");
		
    phrase = br.readLine ();
		
    int amountOfChar = 0, numOfChars = 0;
		
    do  {
		
        try  {
			
            char[] tempArr = phrase.toCharArray ();
				
            numOfChars = tempArr.length;
				
            amountOfChar = 0;
				
            for (int i = 0;
				
            i < numOfChars;
				 i ++)  {
				
                if ((tempArr [0] == tempArr [i]) && ((tempArr [0] >= 'A' && tempArr [0] <= 'Z') || (tempArr [0] >= 'a' && tempArr [0] <= 'z'))) amountOfChar ++;
					
            
				}
            if (amountOfChar != 0) System.out.println (tempArr [0] + " " + amountOfChar + " Times");
				
            phrase = phrase.replace ("" + tempArr [0], "");
				
        
			} catch (Exception ex)  {
			
        
			}
    
		} while (numOfChars != 1);
		

	}


}