public class GPTCloneBench  {

static long countLines(InputStream ins) throws IOException  {
	
    try (LineNumberReader lnr = new LineNumberReader(new InputStreamReader(ins)))  {
		
        char[] buf = new char[1024];
			
        int n = 0;
			
        int previousN = -1;
			        while ((n = lnr.read(buf)) != -1)  {
			
            previousN = n;
				
        
			}
        int lineNumber = lnr.getLineNumber();
			
        if (previousN == -1)  {
			
            return 0;
				
        
			} else  {
			
            char lastChar = buf[previousN - 1];
				
            if (lastChar == '\n' || lastChar == '\r')  {
				
                return lineNumber;
					
            
				}
        
			}
        return lineNumber + 1;
			
    
		}

	}


}