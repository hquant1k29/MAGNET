public class GPTCloneBench  {

 public static byte [] readBytes (InputStream inputStream) throws IOException  {
	
    int initialBuffSize  = 32 * 1024;
		
    int multiplySize  = 2;
		
    byte [] buffer = new byte[initialBuffSize];
		
    int bufferSize = 0;
		
    while(true)  {
		
        int read = inputStream.read(buffer, 0, initialBuffSize);
			
        if (read == -1)  {
			
            return Arrays.copyOf(buffer, bufferSize);
				
        
			}
        bufferSize += read;
			
        if (bufferSize == initialBuffSize)  {
			
            buffer = Arrays.copyOf(buffer, initialBuffSize * multiplySize);
				
            multiplySize *=2;
				
        
			}
    
		}

	}


}