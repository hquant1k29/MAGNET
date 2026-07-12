public class GPTCloneBench  {

public static void main (String [] args) throws FileNotFoundException  {
	
    String str = "this is line one\n" + "this is line two\n" + "This is line three";
		
    Pattern pat = Pattern.compile ("this");
		
    Scanner scnr = new Scanner (str);
		
    while (scnr.hasNextLine ())  {
		
        String currline = scnr.nextLine ();
			
        Matcher match = pat.matcher (currline);
			
        if (match.find ())  {
			
            System.out.println (currline);
				
        
			}
    
		}

	}


}