public class GPTCloneBench  {

public static void main (String [] args)  {
	
    System.out.println ("Enter your username (should contain 6 characters): ");
		
    String s = new Scanner (System.in).nextLine ();
		
    while(s.length () < 6)  {
		
        System.out.println ("Invalid username. Try again: ");
			
        s = new Scanner (System.in).nextLine ();
			
    
		}
    System.out.println ("Accepted username: " + s);
		    System.out.println ("Enter your age: ");
		
    int a = new Scanner (System.in).nextInt ();
		
    System.out.println ("Accepted age: " + a);
		    System.out.println ("Enter your gender: ");
		
    String sex = new Scanner (System.in).nextLine ();
		
    System.out.println ("Accepted gender: " + sex);
		

	}


}