public class GPTCloneBench  {

public static int countLines(File input) throws IOException  {
	
    int count = 0;
		
    try(InputStream is = new BufferedInputStream(new FileInputStream(input)))  {
		
        byte [] c = new byte[1024];
			
        int readChars;
			
        boolean endsWithoutNewLine = false;
			
        while ((readChars = is.read(c)) != -1 )  {
			
            for (int i = 0;
				 i < readChars;
				 i++)  {
				
                if (c[i] == '\n') count++;
					
            
				}
            endsWithoutNewLine = (c[readChars - 1] != '\n');
				
        
			}
        if (endsWithoutNewLine) count++;
			
        return count;
			
    
		}

	}


}