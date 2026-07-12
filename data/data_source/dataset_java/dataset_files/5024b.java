public class GPTCloneBench  {

public static void main (String [] args) throws IOException  {
	
    BufferedReader br = new BufferedReader (new InputStreamReader (System.in));
		
    System.out.print ("Enter String:");
		
    String userString = br.readLine ();
		
    System.out.print ("Enter Integer:");
		
    try  {
		
        int userInt = Integer.parseInt (br.readLine ());
			
    
		} catch (NumberFormatException nfe)  {
		
        System.err.println ("Invalid Format!");
			
    
		}

	}


}