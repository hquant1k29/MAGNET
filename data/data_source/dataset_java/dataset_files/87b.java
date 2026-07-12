public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner input = new Scanner (System.in);
		
    final int valid = 6;
		
    Scanner one = new Scanner (System.in);
		
    System.out.println ("Enter your username: ");
		
    String s = one.nextLine ();
		
    if (s.length () < valid)  {
		
        System.out.println ("Username is not valid!");
			
        System.out.println ("User name must have at least " + valid + " characters");
			
        System.out.println ("Please enter again: ");
			
        s = one.nextLine ();
			
    
		}
    System.out.println ("Username accepted is: " + s);
		
    Scanner two = new Scanner (System.in);
		
    System.out.println ("Enter age: ");
		
    int a = two.nextInt ();
		
    System.out.println ("Age accepted is: " + a);
		
    Scanner three = new Scanner (System.in);
		
    System.out.println ("Enter your sex: ");
		
    String sex = three.nextLine ();
		
    System.out.println ("Sex accepted is: " + sex);
		

	}


}