public class GPTCloneBench  {

public static int getHours()  {
	
    int hours;
		
    
    while (true)  {
		
        if (console.hasNextInt())  {
			
            hours = console.nextInt();
				
            console.nextLine();
				
            if (hours >= 0)  {
				
                System.out.println("**hours input accepted**");
					
                break;
					
            
				}
        
			} else  {
			
            console.nextLine();
				
            System.out.println("Invalid input, please re-enter the hours again:");
				
        
			}
    
		}
    return hours;
		

	}


}