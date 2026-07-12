public class GPTCloneBench  {

 public static byte [] readBytes (InputStream inputStream) throws IOException  {
	
      int buffSize  = 32 * 1024;
		
      byte [] buffer = new byte[buffSize];
		
      int bufferSize = 0;
		
      while(true)  {
		
        int read = inputStream.read(buffer, bufferSize, buffSize);
			
        if (read == -1)  {
			
            return Arrays.copyOf(buffer, bufferSize);
				
        
			}
        bufferSize += read;
			
        if (bufferSize == buffSize)  {
			
            buffer = Arrays.copyOf(buffer, buffSize * 2);
				
        
			}
    
		}

	}


}