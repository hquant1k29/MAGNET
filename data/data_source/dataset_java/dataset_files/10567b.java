public class GPTCloneBench  {

public static int getHours()  {
	
    while (true)  {
		
        System.out.println("Enter the hours:");
			
        if (console.hasNextInt())  {
			
            int hours = console.nextInt();
				
            console.nextLine();
				
            System.out.println("**hours input accepted**");
				
            return hours;
				
        
			} 
        console.nextLine();
			
        System.out.println("Invalid input, please re-enter the hours again:");
			
    
		}

	}


}