public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Scanner process = new Scanner (System.in);
		
    final int length = 6;
		
    Scanner one = new Scanner (System.in);
		
    System.out.println ("Enter your username: ");
		
    String name = one.nextLine ();
		
    if (name.length () < length)  {
		
        System.out.println ("Your username must be minimum of " + length + " characters long");
			
        System.out.println ("Enter your username again: ");
			
        name = one.nextLine ();
			
    
		}
    System.out.println ("Username accepted: " + name);
		
    Scanner two = new Scanner (System.in);
		
    System.out.println ("Enter your age: ");
		
    int age = two.nextInt ();
		
    System.out.println ("Age accepted: " + age);
		
    Scanner three = new Scanner (System.in);
		
    System.out.println ("Enter your gender: ");
		
    String sex = three.nextLine ();
		
    System.out.println ("Gender accepted: " + sex);
		

	}


}