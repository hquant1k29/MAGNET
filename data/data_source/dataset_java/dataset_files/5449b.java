public class GPTCloneBench  {

public static void Main (String [] args) throws IOException  {
	
    char ch;
		
    BufferedReader br = new BufferedReader (new InputStreamReader (System.in));
		
    System.out.print (" Enter the statement:");
		
    ch = br.readLine ().charAt(0);
		
    int count = 0, length = 0;
		
    do  {
		
        try  {
			
            char [] name = String.valueOf(ch).toCharArray();
				
            length = name.length;
				
            count = 0;
				
            for (int j = 0;
				
            j < length;
				 j ++)  {
				
                if ((name [0] >= 65 && name [0] <= 91) || (name [0] >= 97 && name [0] <= 123)) count++;
					
            
				}
            if (count != 0) System.out.println (name [0] + " " + count + " Times");
				
            for (int k = 0;
				 k < length;
				 k++)  {
				
               if (name[k] == name[0])  {
					
                   name[k] = ' ';
						
               
					}
            
				}
            ch = String.valueOf(name).replaceAll(" ", "").charAt(0);
				
        
			} catch (Exception ex) {
			
        
			}
    
		} while (length != 1);
		

	}


}