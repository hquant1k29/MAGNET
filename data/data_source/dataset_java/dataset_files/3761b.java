public class GPTCloneBench  {

 public static void main (String [] args) throws IOException  {
	
    String sent;
		
    BufferedReader br = new BufferedReader (new InputStreamReader (System.in));
		
    System.out.println ("Enter the Statement:");
		
    sent = br.readLine ();
		
    int charCount = 0, arrLength = 0;
		
    do  {
		
        try  {
			
            char[] array = sent.toCharArray ();
				
            arrLength = array.length;
				
            charCount = 0;
				
            for (int i = 0;
				
            i < arrLength;
				 i ++)  {
				
                if ((array [0] == array [i]) && ((array [0] >= 'A' && array [0] <= 'Z') || (array [0] >= 'a' && array [0] <= 'z'))) charCount ++;
					
            
				}
            if (charCount != 0) System.out.println (array [0] + " " + charCount + " Times");
				
            sent = sent.replace ("" + array [0], "");
				
        
			} catch (Exception ex)  {
			
        
			}
    
		} while (arrLength != 1);
		

	}


}