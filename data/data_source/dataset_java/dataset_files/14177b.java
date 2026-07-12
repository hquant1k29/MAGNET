public class GPTCloneBench  {

char wf ()  {
	
    char option;
		
    while (true)  {
		
        System.out.println("What is your choice? (x/o)");
			
        option = new java.util.Scanner(System.in).nextLine().toLowerCase().charAt(0);
			
        if (option == 'x' || option == 'o') return option;
			
    
		}   

	}


}