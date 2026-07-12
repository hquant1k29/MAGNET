public class GPTCloneBench  {

char wf ()  {
	
    char c;
		
    while (true)  {
		
        System.out.println("What is your choice? (x/o)");
			
        c = new java.util.Scanner(System.in).next().charAt(0);
			
        if (c == 'x' || c == 'o') break;
			
    
		}
    return c;
		

	}


}