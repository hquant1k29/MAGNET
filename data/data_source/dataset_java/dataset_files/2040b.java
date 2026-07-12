public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner input = new Scanner (System.in);
		
    final int valid = 6;
		
    Scanner one = new Scanner (System.in);
		
    System.out.print ("Input your username: ");
		
    String s = one.nextLine ();
		
    if (s.length () < valid)  {
		
        System.out.println ("The username is invalid");
			
        System.out.println ("It should be length of " + valid + " characters");
			
        System.out.println ("Please provide again: ");
			
        s = one.nextLine ();
			
    
		}
    System.out.println ("Your username is " + s);
		
    Scanner two = new Scanner (System.in);
		
    System.out.print ("What is your age: ");
		
    int a = two.nextInt ();
		
    System.out.println ("You've entered age " + a);
		
    Scanner three = new Scanner (System.in);
		
    System.out.print ("Mention your sex: ");
		
    String sex = three.nextLine ();
		
    System.out.println ("You mentioned " + sex);
		

	}


}