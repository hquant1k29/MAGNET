public class GPTCloneBench  {

public static int getHours()  {
	
    while(true)  {
		
        System.out.print("Enter hours: ");
			
        if(console.hasNextInt())  {
			
            int hours = console.nextInt();
				
            console.nextLine();
				
            System.out.println("**hours input accepted**");
				
            return hours;
				
        
			} else  {
			
            console.nextLine();
				
        
			}
    
		}

	}


}