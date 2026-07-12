public class GPTCloneBench  {

public static void main (String [] args) throws IOException  {
	
    BufferedReader br = new BufferedReader (new InputStreamReader (System.in));
		
    System.out.print ("Give a string:");
		
    String s = br.readLine ();
		
    System.out.print ("Insert a number:");
		
    try  {
		
        int i = Integer.parseInt (br.readLine ());
			
    
		} catch (NumberFormatException nfe)  {
		
        System.err.println ("That is not a number!");
			
    
		}

	}


}