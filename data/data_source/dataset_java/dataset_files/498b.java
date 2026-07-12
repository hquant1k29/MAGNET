public class GPTCloneBench  {

public static void main (String [] args) throws FileNotFoundException  {
	
    String s = "this is line one\n" + "this is line two\n" + "This is line three";
		
    Pattern pat = Pattern.compile ("this");
		
    Scanner scnr = new Scanner (s);
		
    while (scnr.hasNextLine ())  {
		
        String ln = scnr.nextLine ();
			
        Matcher mtchr = pat.matcher (ln);
			
        if (mtchr.find ())  {
			
            System.out.println (ln);
				
        
			}
    
		}

	}


}