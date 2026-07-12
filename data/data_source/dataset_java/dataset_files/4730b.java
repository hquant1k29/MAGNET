public class GPTCloneBench  {

 public static void main (String [] args) throws IOException  {
	
    BufferedReader br = new BufferedReader (new InputStreamReader (System.in));
		
    System.out.print ("Input a string:");
		
    String s = br.readLine ();
		
    System.out.print ("Input an integer:");
		
    try  {
		
        int i = Integer.parseInt (s);
			
    
		} catch (NumberFormatException nfe)  {
		
        System.err.println ("Format not accepted!");
			
    
		}

	}


}