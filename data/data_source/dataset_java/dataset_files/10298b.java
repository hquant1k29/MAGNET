public class GPTCloneBench  {

public static void main (String [] args)  {
	
    char[] pass =  {
		'a', 'd', 'm', 'i', 'n'
		};
    Scanner input = new Scanner(System.in);
		
    System.out.print ("Enter password: ");
		
    char[] test = input.nextLine().toCharArray();
		
    boolean access = true;
		
    if (pass.length != test.length)  {
		
        access = false;
			
    
		} else  {
		
        for (int i = 0;
			 i < pass.length;
			 i++)  {
			
            if (pass[i] != test[i])  {
				
                access = false;
					
                break;
					
            
				}
        
			}
    
		}
    System.out.println (access ? "Access granted" : "Access denied");
		

	}


}