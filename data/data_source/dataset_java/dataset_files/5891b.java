public class GPTCloneBench  {

char wf()  {
	
    Scanner input = new Scanner (System.in);
		
    System.out.println ("What is your choice? (x/o)");
		
    if (input.hasNext())  {
		
        choice = input.nextLine().charAt (0);
			
        while (choice != 'x' && choice != 'o')  {
			
            System.out.println ("You must enter x or o!");
				
            choice = input.nextLine().charAt (0);
				
        
			}
    
		}
    return choice;
		

	}


}