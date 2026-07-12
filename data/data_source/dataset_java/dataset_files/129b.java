public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Scanner input = new Scanner (System.in);
		
    final int require = 6;
		
    Scanner one = new Scanner (System.in);
		
    System.out.println ("Input your username: ");
		
    String s = one.nextLine ();
		
    if (s.length () < require)  {
		
        System.out.println ("Username must be at least " + require + " characters long");
			
        System.out.println ("Input your username again: ");
			
        s = one.nextLine ();
			
    
		}
    System.out.println ("Username accepted: " + s);
		
    Scanner two = new Scanner (System.in);
		
    System.out.println ("Please enter your age: ");
		
    int a = two.nextInt ();
		
    System.out.println ("Age accepted: " + a);
		
    Scanner three = new Scanner (System.in);
		
    System.out.println ("Please enter your gender: ");
		
    String sex = three.nextLine ();
		
    System.out.println ("Gender accepted: " + sex);
		

	}


}