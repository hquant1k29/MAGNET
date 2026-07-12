public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner in = new Scanner (System.in);
		
    System.out.print ("Please enter user name : ");
		
    String username = in.nextLine ();
		
    System.out.println ("You entered : " + username);
		
    BufferedReader reader = new BufferedReader (new InputStreamReader (System.in));
		
    System.out.print ("Please enter user name : ");
		
    try  {
		
        username = reader.readLine ();
			
    
		} catch (IOException e)  {
		
        e.printStackTrace ();
			
    
		}
    System.out.println ("You entered : " + username);
		
    Console console = System.console ();
		
    username = console.readLine ("Please enter user name : ");
		
    System.out.println ("You entered : " + username);
		

	}


}