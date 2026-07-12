public class GPTCloneBench  {

public static int getHours()  {
	
    while (!console.hasNextInt())  {
		
        console.next();
			
        System.out.println("Invalid input, please re-enter the hours again:");
			
    
		}
    int hours = console.nextInt();
		
    System.out.println("**hours input accepted**");
		
    return hours;
		

	}


}