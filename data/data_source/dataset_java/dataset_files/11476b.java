public class GPTCloneBench  {

char wf ()  {
	
    String choice = "";
		
    while (!choice.equals("x") && !choice.equals("o"))  {
		
        System.out.println("What is your choice? (x/o)");
			
        choice = new java.util.Scanner(System.in).nextLine();
			
    
		}
    return choice.charAt(0);
		

	}


}