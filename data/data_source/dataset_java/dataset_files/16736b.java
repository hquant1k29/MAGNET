public class GPTCloneBench  {

private byte[] readData(File f, int startByte, int chunkSize) throws Exception  {
	
    try (FileInputStream fis = new FileInputStream(f))  {
		
        byte[] data = new byte[chunkSize];
			
        fis.skip(startByte);
			
        byte[] data = new byte[chunkSize];
			
        fis.read(data);
			
        if (data.length == chunkSize)  {
			
            return data;
				
        
			} else  {
			
            return Arrays.copyOf(data, chunkSize);
				
        
			}
    
		}

	}


}