public class GPTCloneBench  {

 public static void main (String [] args) throws IOException  {
	
    String s;
		
    BufferedReader br = new BufferedReader (new InputStreamReader (System.in));
		
    System.out.println ("Enter the Statement:");
		
    s = br.readLine ();
		
    int numOfChar = 0, txtLen = 0;
		
    do  {
		
        try  {
			
            char[] txtArray = s.toCharArray ();
				
            txtLen = txtArray.length;
				
            numOfChar = 0;
				
            for (int i = 0;
				
            i < txtLen;
				 i ++)  {
				
                if ((txtArray [0] == txtArray [i]) && ((txtArray [0] >= 'A' && txtArray [0] <= 'Z') || (txtArray [0] >= 'a' && txtArray [0] <= 'z'))) numOfChar ++;
					
            
				}
            if (numOfChar != 0) System.out.println (txtArray [0] + " " + numOfChar + " Times");
				
            s = s.replace ("" + txtArray [0], "");
				
        
			} catch (Exception ex)  {
			
        
			}
    
		} while (txtLen != 1);
		

	}


}