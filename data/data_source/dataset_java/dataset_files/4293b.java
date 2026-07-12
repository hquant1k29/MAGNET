public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner input = new Scanner (System.in);
		
    final int valid = 6;
		
    Scanner one = new Scanner (System.in);
		
    System.out.println ("Please type your username: ");
		
    String s = one.nextLine ();
		
    if (s.length () < valid)  {
		
        System.out.println ("The username is invalid");
			
        System.out.println ("It should contain " + valid + " characters");
			
        System.out.println ("Try again: ");
			
        s = one.nextLine ();
			
    
		}
    System.out.println ("Your username is " + s);
		
    Scanner two = new Scanner (System.in);
		
    System.out.println ("Type your age: ");
		
    int a = two.nextInt ();
		
    System.out.println ("You've entered age " + a);
		
    Scanner three = new Scanner (System.in);
		
    System.out.println ("Provide your sex: ");
		
    String sex = three.nextLine ();
		
    System.out.println ("You provided " + sex);
		

	}


}