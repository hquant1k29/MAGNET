public class GPTCloneBench  {

public static void main(String [] args)  {
	
    final int LENGTH = 6;
		
    System.out.println ("Enter your username: ");
		
    String uname;
		
    Scanner s = new Scanner(System.in);
		
    while ((uname = s.nextLine()).length() < LENGTH)  {
		
        System.out.println("Enter a valid username. User name must contain " + LENGTH + " characters. Enter again: ");
			
    
		}    System.out.println ("Username accepted: " + uname);
		
    System.out.println("Enter your age: ");
		
    int age = s.nextInt();
		
    System.out.println ("Age accepted: " + age);
		
    s.nextLine();
		 // Consume newline
    System.out.println("Enter your sex: ");
		
    String sex = s.nextLine();
		
    System.out.println ("Sex accepted: " + sex);
		

	}


}