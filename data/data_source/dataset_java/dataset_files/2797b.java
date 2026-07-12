public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner input = new Scanner (System.in);
		
    final int valid = 6;
		
    Scanner one = new Scanner (System.in);
		
    System.out.println ("Please enter user name: ");
		
    String s = one.nextLine ();
		
    if (s.length () < valid)  {
		
        System.out.println ("Username is not valid");
			
        System.out.println ("Username must be at least " + valid + " characters long");
			
        System.out.println ("Please enter again: ");
			
        s = one.nextLine ();
			
    
		}
    System.out.println ("Username accepted: " + s);
		
    Scanner two = new Scanner (System.in);
		
    System.out.println ("Please enter age: ");
		
    int a = two.nextInt ();
		
    System.out.println ("Age accepted is: " + a);
		
    Scanner three = new Scanner (System.in);
		
    System.out.println ("Please enter your sex: ");
		
    String sex = three.nextLine ();
		
    System.out.println ("Sex accepted: " + sex);
		

	}


}