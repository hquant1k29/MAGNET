public class GPTCloneBench  {

 char wf ()  {
	
    System.out.println ("What is your choice? (x/o)");
		
    Scanner inputScan = new Scanner (System.in);
		
    char choice = inputScan.next().charAt(0);
		
    do  {
		
        if (choice != 'x' && choice != 'o')  {
			
            System.out.println ("You must enter x or o!");
				
            choice = inputScan.next().charAt(0);
				
        
			}
    
		}
    while (choice != 'x' && choice != 'o');
		
    return choice;
		

	}


}