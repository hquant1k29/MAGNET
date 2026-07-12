public class GPTCloneBench  {

public static int getHours()  {
	
    while (true)  {
		
        try  {
			
            return console.nextInt();
				
        
			} catch (InputMismatchException ex)  {
			
            console.nextLine();
				
            System.out.println("Invalid input, please re-enter the hours again:");
				
        
			}
    
		}

	}


}