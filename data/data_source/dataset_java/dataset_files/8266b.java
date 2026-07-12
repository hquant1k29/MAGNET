public class GPTCloneBench  {

public static void main (String [] args) {
	
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
    String pass = "admin";
		
    System.out.println ("Enter password: ");
		
    try  {
		
        String test = br.readLine();
			
        if (!test.equals(pass))  {
			
        for (int i = 0;
				 i < 2;
				 i++)  {
				
            System.out.println ("Enter password again: ");
					
            test = br.readLine();
					
            if (test.equals(pass))  {
					
            System.out.println ("Access granted");
						
            break;
						
            
					} else  {
					
            System.out.println ("Access denied");
						
            
					}
        
				}
        
			} else  {
			
        System.out.println ("Access granted");
				
        
			}
    
		} catch(IOException e) {
		
        e.printStackTrace();
			
    
		}

	}


}