public class GPTCloneBench  {

 public static int countLines (File input) throws IOException  {
	
	int count = 0;
		
	try (InputStreamReader isr = new InputStreamReader (new FileInputStream (input)) )  {
		
	    int ch = 0;
			
	    while ((ch = isr.read ()) != - 1)  {
			
		if (ch == '\n') count++;
				
	    
			}
	    return count + 1;
			
	
		} 

	}


}