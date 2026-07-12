public class GPTCloneBench  {

char wf ()  {
	
    System.out.println("What is your choice? (x/o)");
		
    String str = new java.util.Scanner(System.in).nextLine();
		
    char choice = str.charAt(0);
		
    return (choice == 'x' || choice == 'o') ? choice : wf();
		

	}


}