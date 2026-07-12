public class GPTCloneBench  {

 public static int countLines(File input) throws IOException  {
	
    try (LineNumberReader lnr = new LineNumberReader(new FileReader(input)))  {
		
        lnr.skip(Long.MAX_VALUE);
			
        return lnr.getLineNumber() + 1;
			
    
		}

	}


}