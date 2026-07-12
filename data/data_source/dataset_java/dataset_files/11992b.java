public class GPTCloneBench  {

 public static int countLines(File input) throws IOException  {
	
    try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(input)))  {
		
        byte[] c = new byte[1024];
			
        int count = 0, readChars;
			
        while ((readChars = bis.read(c)) != -1)  {
			
            for (int i = 0;
				 i < readChars;
				 ++i)  {
				
                if (c[i] == '\n') ++count;
					
            
				}
        
			}
        return count;
			
    
		}

	}


}