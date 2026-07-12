public class GPTCloneBench  {

 public static void main (String [] args) throws IOException  {
	
    String statement;
		
    BufferedReader br = new BufferedReader (new InputStreamReader (System.in));
		
    System.out.println ("Enter the Statement:");
		
    statement = br.readLine ();
		
    int count = 0, numOfChars = 0;
		
    do  {
		
        try  {
			
            char[] tempArr = statement.toCharArray ();
				
            numOfChars = tempArr.length;
				
            count = 0;
				
            for (int i = 0;
				
            i < numOfChars;
				 i ++)  {
				
                if ((tempArr [0] == tempArr [i]) && ((tempArr [0] >= 'A' && tempArr [0] <= 'Z') || (tempArr [0] >= 'a' && tempArr [0] <= 'z'))) count ++;
					
            
				}
            if (count != 0) System.out.println (tempArr [0] + " " + count + " Times");
				
            statement = statement.replace ("" + tempArr [0], "");
				
        
			} catch (Exception ex)  {
			
        
			}
    
		} while (numOfChars != 1);
		

	}


}