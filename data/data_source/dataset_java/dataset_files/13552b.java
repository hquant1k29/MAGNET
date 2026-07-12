public class GPTCloneBench  {

public static int getHours()  {
	
    int hours = -1;
		
    do  {
		
        System.out.println("Please enter the number of hours:");
			
        if (console.hasNextInt())  {
			
            hours = console.nextInt();
				
            if (hours >= 0)  {
				
                System.out.println("**hours input accepted**");
					
                break;
					
            
				}
        
			}
        console.nextLine();
			 
    
		} while (true);
		
    return hours;
		

	}


}