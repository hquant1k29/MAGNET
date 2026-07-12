public class GPTCloneBench  {

  public static void main (String [] args) throws IOException  {
	
    String ch;
		
    BufferedReader br = new BufferedReader (new InputStreamReader (System.in));
		
    System.out.print ("Enter the Statement:");
		
    ch = br.readLine ();
		
    int count = 0, len = 0;
		
    do  {
		
        try  {
			
            char name [] = ch.toCharArray ();
				
            len = name.length;
				
            count = 0;
				
            for (int j = 1;
				
            j < len;
				 j ++)  {
				
                if ((name [1] == name [j]) && ((name [1] >= 65 && name [1] <= 91) || (name [1] >= 97 && name [1] <= 123))) count ++;
					
            
				}
            if (count != 0) System.out.println (name [1] + " " + count + " Times");
				
            ch = ch.replace ("" + name [1], "");
				
        
			} catch (Exception ex)  {
			
        
			}
    
		} while (len != 1);
		

	}


}