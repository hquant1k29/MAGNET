public class GPTCloneBench  {

char wf3 ()  {
	
Scanner input = new Scanner(System.in);
		
    System.out.println ("What is your choice? (yes/no)");
		
    if (input.findInLine (".") != null)  {
		
        choice = input.findInLine (".").charAt (0);
			
        while (choice != 'yes' && choice != 'no')  {
			
            System.out.println ("You must enter yes or no!");
				
            choice = input.findInLine (".").charAt (0);
				
        
			}
    
		}
    return choice;
		

	}


}