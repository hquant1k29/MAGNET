public class GPTCloneBench  {

 static long countLines (InputStream is) throws IOException  {
	
        LineNumberReader lnr = new LineNumberReader(new InputStreamReader(is));
		        
        lnr.skip(Long.MAX_VALUE);
		
        int lineNumber = lnr.getLineNumber()+1;
		
        return lineNumber;
		

	}


}