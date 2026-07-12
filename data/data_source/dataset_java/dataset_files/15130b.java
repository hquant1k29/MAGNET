public class GPTCloneBench  {

 static long countLines (InputStream is) throws IOException  {
	 
        long lineCount = 0;
		 
        try  {
		 
            byte[] c = new byte[1024];
			 
            int readChars = 0;
			 
            while ((readChars = is.read(c)) != -1)  {
			 
                for (int i = 0;
				 i < readChars;
				 ++i)  {
				 
                    if (c[i] == '\n') 
                        ++lineCount;
					 
                
				} 
            
			} 
            return lineCount == 0 ? 1 : lineCount;
			 
        
		}
        catch(Exception ex)  {
		
            ex.printStackTrace();
			 
        
		} 

	}


}