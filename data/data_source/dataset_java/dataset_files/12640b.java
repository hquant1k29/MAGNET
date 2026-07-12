public class GPTCloneBench  {

 public static byte [] readBytes (InputStream inputStream) throws IOException  {
	
    final int defaultSize  = 32 * 1024;
		
    int multiplySize  = defaultSize;
		
    int maxBufferSize  = 10 * defaultSize;
		
    byte [] buffer = new byte[defaultSize];
		
    int bufferSize = 0;
		
    while(true)  {
		
        int read = inputStream.read(buffer, 0, defaultSize);
			
        if (read == -1)  {
			
            return Arrays.copyOf(buffer, bufferSize);
				
        
			}
        bufferSize += read;
			
        if (bufferSize == defaultSize && bufferSize < maxBufferSize)  {
			
            buffer = Arrays.copyOf(buffer, multiplySize * 2);
				
            multiplySize *=2;
				
        
			}
    
		}

	}


}