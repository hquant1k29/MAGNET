public class GPTCloneBench  {

private byte[] readData(File f, int startByte, int chunkSize) throws Exception  {
	
    FileInputStream fis = new FileInputStream(f);
		
    fis.skip(startByte);
		
    byte[] data = new byte[chunkSize];
		
    int n = fis.read(data);
		
    fis.close();
		
    return n == chunkSize ? data : Arrays.copyOf(data, n);
		

	}


}