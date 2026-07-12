public class GPTCloneBench  {

    private byte [] readData (File f, int startByte, int chunkSize) throws Exception  {
	
    byte[] output = new byte[chunkSize];
		
    int position = 0;
		    try(RandomAccessFile ra = new RandomAccessFile(f, "r"))  {
		
        ra.seek( startByte );
			
        int resultSize = ra.read(output);
			
        if (resultSize < chunkSize)  {
			
            return Arrays.copyOf(output, resultSize);
				
        
			}
    
		}
    return output;
		

	}


}