public class GPTCloneBench  {

public static void main(String[] args)  {
	
    System.out.println("Talk to me, friend! To leave, say '" + EXIT_COMMAND + "'");
		
    Scanner scan = new Scanner(System.in);
		
    while (true)  {
		
        System.out.print("Your words: ");
			
        String speech = scan.nextLine();
			
        if (speech.equalsIgnoreCase(EXIT_COMMAND))  {
			
            System.out.println("Farewell.");
				
            scan.close();
				
            break;
				
        
			}
        System.out.println(speech);
			
        System.out.println("---Response---");
			
    
		}

	}


}