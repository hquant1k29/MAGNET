public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner input = new Scanner (System.in);
		
    final int valid = 6;
		
    Scanner one = new Scanner (System.in);
		
    System.out.println ("Enter a username that is six characters long: ");
		
    String s = one.nextLine ();
		
    if (s.length () < valid)  {
		
        System.out.println ("Username not valid length");
			
        System.out.println ("Please enter a username that is " + valid + " characters long");
			
        System.out.println ("Enter again: ");
			
        s = one.nextLine ();
			
    
		}
    System.out.println ("Username accepted: " + s);
		
    Scanner two = new Scanner (System.in);
		
    System.out.println ("Enter your age: ");
		
    int a = two.nextInt ();
		
    System.out.println ("Age accepted: " + a);
		
    Scanner three = new Scanner (System.in);
		
    System.out.println ("Enter your gender: ");
		
    String sex = three.nextLine ();
		
    System.out.println ("Gender accepted: " + sex);
		

	}


}