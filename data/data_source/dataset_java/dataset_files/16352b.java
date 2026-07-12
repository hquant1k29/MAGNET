public class GPTCloneBench  {

char wf ()  {
	
    java.util.Scanner scanner = new java.util.Scanner(System.in);
		
    String choice;
		
    do  {
		
        System.out.println("What is your choice? (x/o)");
			
        choice = scanner.nextLine().toLowerCase();
			
    
		} while (!(choice.equals("x") || choice.equals("o")));
		
    return choice.charAt(0);
		

	}


}