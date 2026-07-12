public class GPTCloneBench  {

  public static void main (String [] args) throws IOException  {
	
    String ch;
		
    BufferedReader br = new BufferedReader (new InputStreamReader (System.in));
		
    System.out.println ("Enter the Statement:");
		
    ch = br.readLine ();
		
    int counter = 0, len = 0;
		
    do  {
		
        try  {
			
            char[] name = ch.toCharArray ();
				
            len = name.length;
				
            counter = 0;
				
            for (int j = 0;
				 j < len;
				 j ++)  {
				
                if (name[0] == name[j] && ((name[0]>= 65 && name[0] <= 91) || (name[0] >= 97 && name[0] <= 123))) 
                    counter++;
					
            
				}
            if (counter != 0)
                System.out.println (name[0] + " " + counter + " Times");
				
            ch = ch.replace ("" + name[0], "");
				
        
			} catch (Exception e)  {
			
        
			}
    
		} while (len != 1);
		

	}


}