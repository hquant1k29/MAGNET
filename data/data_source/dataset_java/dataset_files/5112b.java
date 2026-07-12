public class GPTCloneBench  {

public static void main (String [] args) throws FileNotFoundException  {
	
    String str = "this is line one\n" + "this is line two\n" + "This is line three";
		
    Pattern regex = Pattern.compile ("this");
		
    Scanner scn = new Scanner (str);
		
    while (scn.hasNextLine ())  {
		
        String lne = scn.nextLine ();
			
        Matcher mtc = regex.matcher (lne);
			
        if (mtc.find ())  {
			
            System.out.println (lne);
				
        
			}
    
		}

	}


}