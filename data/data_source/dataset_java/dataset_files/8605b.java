public class GPTCloneBench  {

 public static int getHours()  {
	
    int hours = 0;
		
    boolean hoursNotOk = true;
		
    while (hoursNotOk)  {
		
        try  {
			
            Scanner in = new Scanner(System.in);
				
            System.out.println("Here");
				
            hours = in.nextInt();
				
            hoursNotOk = false;
				
        
			} catch (InputMismatchException ex)  {
			
            System.out.println(", please re-enter the hours again:");
				
            ex.printStackTrace();
				
        
			}
    
		}
    System.out.println("**hours input accepted**");
		
    return hours;
		

	}


}