public class GPTCloneBench  {

public static void main(String[] args)  {
	
    System.out.println ("Enter your username (6 or more characters): ");
		
    Scanner input = new Scanner(System.in);
		
    String s = input.nextLine ();
		
    while(s.length () < 6)  {
		
        System.out.println ("Invalid username. Try again: ");
			
        s = input.nextLine ();
			
    
		}
    System.out.println ("Username accepted: " + s);
		    System.out.println ("Enter your age: ");
		
    int a = input.nextInt ();
		
    input.nextLine();
		 // consume dangling newline
    System.out.println ("Age accepted: " + a);
		    System.out.println ("Enter your sex: ");
		
    String sex = input.nextLine ();
		
    System.out.println ("Sex accepted: " + sex);
		

	}


}