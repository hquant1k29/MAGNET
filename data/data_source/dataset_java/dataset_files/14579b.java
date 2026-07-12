public class GPTCloneBench  {

char wf ()  {
	
    char choice = 0;
		
    do  {
		
        System.out.println("What is your choice? (x/o)");
			
        choice = new java.util.Scanner(System.in).next().charAt(0);
			
    
		} while (!(choice == 'x' || choice == 'o'));
		
    return choice;
		

	}


}