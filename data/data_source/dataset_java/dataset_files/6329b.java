public class GPTCloneBench  {

 public static int getHours()  {
	
    int hours = 0;
		
    do  {
		
        try  {
			
            Scanner sc = new Scanner(System.in);
				
            System.out.println("Here");
				
            hours = sc.nextInt();
				
        
			} catch (InputMismatchException e)  {
			
            System.out.println(", please re-enter the hours again:");
				
            continue;
				
        
			}
        System.out.println("**hours input accepted**");
			
        break;
			
    
		} while (true);
		
    return hours;
		

	}


}