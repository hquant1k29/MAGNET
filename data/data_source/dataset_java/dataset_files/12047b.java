public class GPTCloneBench  {

private byte[] readData(File f, int startByte, int chunkSize) throws Exception  {
	
    BufferedInputStream bis = new BufferedInputStream(new FileInputStream(f));
		
    bis.skip(startByte);
		
    byte[] data = new byte[chunkSize];
		
    bis.read(data, 0, chunkSize);
		
    bis.close();
		
    return data;
		

	}


}