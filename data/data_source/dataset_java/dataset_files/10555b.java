public class GPTCloneBench  {

static long countLines(InputStream is) throws IOException  {
	
    LineNumberReader lnr = new LineNumberReader(new InputStreamReader(is));
		
    lnr.skip(Long.MAX_VALUE);
		
    long lines = lnr.getLineNumber();
		
    lnr.close();
		
    return (lines + 1);
		

	}


}