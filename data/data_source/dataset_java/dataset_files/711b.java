public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Scanner read = new Scanner (System.in);
		
    final int valid = 6;
		
    Scanner one = new Scanner (System.in);
		
    System.out.println ("Please enter your username: ");
		
    String s = one.nextLine ();
		
    if (s.length () < valid)  {
		
        System.out.println ("Username must be at least " + valid + " characters long");
			
        System.out.println ("Enter your username again: ");
			
        s = one.nextLine ();
			
    
		}
    System.out.println ("Username accepted: " + s);
		
    Scanner two = new Scanner (System.in);
		
    System.out.println ("Please enter your age: ");
		
    int a = two.nextInt ();
		
    System.out.println ("Age accepted: " + a);
		
    Scanner three = new Scanner (System.in);
		
    System.out.println ("Please enter your gender: ");
		
    String gender = three.nextLine ();
		
    System.out.println ("Gender accepted: " + gender);
		

	}


}