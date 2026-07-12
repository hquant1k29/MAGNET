public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner input = new Scanner (System.in);
		
    final int valid = 6;
		
    System.out.println ("Enter your username: ");
		
    Scanner one = new Scanner(System.in);
		
    String s = one.nextLine ();
		
    if (s.length () < valid)  {
		
        System.out.println ("Enter a valid username");
			
        System.out.println ("User name must contain " + valid + " characters");
			
        System.out.println ("Enter again: ");
			
        Scanner two = new Scanner(System.in);
			
        s = two.nextLine ();
			
    
		}
    System.out.println ("Username accepted: " + s);
		
    System.out.println ("Enter your age: ");
		
    Scanner three = new Scanner (System.in);
		
    int a = three.nextInt ();
		
    System.out.println ("Age accepted: " + a);
		
    System.out.println ("Enter your sex: ");
		
    Scanner four = new Scanner (System.in);
		
    String sex = four.nextLine ();
		
    System.out.println ("Sex accepted: " + sex);
		

	}


}