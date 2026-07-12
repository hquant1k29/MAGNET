public class GPTCloneBench  {

 public static void main (String [] args) throws IOException  {
	
    String word;
		
    BufferedReader br = new BufferedReader (new InputStreamReader (System.in));
		
    System.out.println ("Enter the Statement:");
		
    word = br.readLine ();
		
    int amountOfChar = 0, len = 0;
		
    do  {
		
        try  {
			
            char[] charArr = word.toCharArray ();
				
            len = charArr.length;
				
            amountOfChar = 0;
				
            for (int i = 0;
				
            i < len;
				 i ++)  {
				
                if ((charArr [0] == charArr [i]) && ((charArr [0] >= 'A' && charArr [0] <= 'Z') || (charArr [0] >= 'a' && charArr [0] <= 'z'))) amountOfChar ++;
					
            
				}
            if (amountOfChar != 0) System.out.println (charArr [0] + " " + amountOfChar + " Times");
				
            word = word.replace ("" + charArr [0], "");
				
        
			} catch (Exception ex)  {
			
        
			}
    
		} while (len != 1);
		

	}


}