public class GPTCloneBench  {

char wf ()  {
	
    java.util.Scanner scanner = new java.util.Scanner(System.in);
		
    String input;
		
    while (true)  {
		
        System.out.println("What is your choice? (x/o)");
			
        input = scanner.nextLine();
			
        if (input.equals("x") || input.equals("o")) return input.charAt(0);
			
    
		}

	}


}