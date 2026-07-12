public class GPTCloneBench  {

char wf ()  {
	
    java.util.Scanner scanner = new java.util.Scanner(System.in);
		
    char choice;
		
    while ((choice = scanner.next().charAt(0)) != 'x' && choice != 'o')  {
		
        System.out.println("You must enter x or o!");
			
    
		}
    return choice;
		

	}


}