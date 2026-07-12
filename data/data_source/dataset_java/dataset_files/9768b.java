public class GPTCloneBench  {

static long countLines (InputStream is) throws IOException  {
	
    char [] buf = new char [8192];
		
    int numberOfLines = 0;
		
    try (LineNumberReader lnr = new LineNumberReader (new InputStreamReader (is)))  {
		
        while (lnr.read (buf) != -1)  {
			
            numberOfLines = lnr.getLineNumber ();
				
        
			}
    
		}
    return numberOfLines;
		

	}


}