public class GPTCloneBench  {

 public static void main (String [] args) throws IOException  {
	
    BufferedReader br = new BufferedReader (new InputStreamReader (System.in));
		
    System.out.print ("Type a string:");
		
    String s = br.readLine ();
		
    System.out.print ("Now, type a number:");
		
    try  {
		
        int i = Integer.parseInt (s);
			
    
		} catch (NumberFormatException nfe)  {
		
        System.err.println ("Incorrect format, please try again!");
			
    
		}

	}


}