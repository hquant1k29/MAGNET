public class GPTCloneBench  {

   private byte [] readData (File file, int startByte, int chunkSize) throws Exception  {
	
    BufferedInputStream bis = new BufferedInputStream(new FileInputStream(file));
		
    bis.skip(startByte);
		
    byte[] buff = new byte[chunkSize];
		
    int readSize = bis.read(buff);
		
    bis.close();
		
    if(readSize == chunkSize)
        return buff;
		
    else 
        return Arrays.copyOf(buff, readSize);
		

	}


}