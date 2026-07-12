public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int valid = 6;
		
    System.out.println ("Enter your username: ");
		
    Scanner sc = new Scanner (System.in);
		
    String  s=sc.nextLine();
		
    if (s.length()<valid)  {
		
        System.out.println ("Enter a valid username must contain " + valid + " characters");
			
        System.out.println ("Enter again: ");
			
        s=sc.nextLine();
			
    
		}
    System.out.println ("Username accepted: " + s);
		
    System.out.println ("Enter your age: ");
		
    int a = sc.nextInt();
		
    System.out.println ("Age accepted: " + a);
		
    System.out.println ("Enter your sex: ");
		
    String sex = sc.nextLine();
		
    System.out.println ("Sex accepted: " + sex);
		

	}


}