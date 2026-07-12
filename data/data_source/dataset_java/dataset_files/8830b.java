public class GPTCloneBench  {

  private byte [] readData (File file, int startByte, int chunkSize) throws Exception  {
	
    FileInputStream fis = new FileInputStream(file);
		
    fis.skip(startByte);
		
    ByteArrayOutputStream baos = new ByteArrayOutputStream();
		
    byte[] buff = new byte[chunkSize];
		
    int readSize = fis.read(buff);
		
    fis.close();
		
    if(readSize == chunkSize)
        return buff;
		
    else 
        return Arrays.copyOf(buff, readSize);
		

	}


}