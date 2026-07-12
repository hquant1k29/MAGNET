public class GPTCloneBench  {

 public static void main (String [] args) throws IOException  {
	
    BufferedReader br = new BufferedReader (new InputStreamReader (System.in));
		
    System.out.print ("Enter a string:");
		
    String s = br.readLine ();
		
    System.out.print ("Enter an integer:");
		
    try  {
		
        int i = Integer.parseInt (s);
			
    
		} catch (NumberFormatException nfe)  {
		
        System.err.println ("Incorrect Format, Please Try Again!");
			
    
		}

	}


}