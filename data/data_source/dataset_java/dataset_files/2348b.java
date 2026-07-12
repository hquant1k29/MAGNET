public class GPTCloneBench  {

public static void main (String [] args) throws IOException  {
	
    BufferedReader br = new BufferedReader (new InputStreamReader (System.in));
		
    System.out.print ("Input String:");
		
    String s = br.readLine ();
		
    System.out.print ("Input Integer:");
		
    try  {
		
        int i = Integer.parseInt (br.readLine ());
			
    
		} catch (NumberFormatException numberExp)  {
		
        System.err.println ("Input not valid!");
			
    
		}

	}


}