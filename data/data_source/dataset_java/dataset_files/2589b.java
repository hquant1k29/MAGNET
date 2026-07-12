public class GPTCloneBench  {

public static void main (String [] args) throws FileNotFoundException  {
	
    String string = "this is line one\n" + "this is line two\n" + "This is line three";
		
    Pattern ptn = Pattern.compile ("this");
		
    Scanner input = new Scanner (string);
		
    while (input.hasNextLine ())  {
		
        String lin = input.nextLine ();
			
        Matcher match = ptn.matcher (lin);
			
        if (match.find ())  {
			
            System.out.println (lin);
				
        
			}
    
		}

	}


}