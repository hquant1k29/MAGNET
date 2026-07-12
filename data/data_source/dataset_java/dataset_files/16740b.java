public class GPTCloneBench  {

private byte[] readData(File f, int startByte, int chunkSize) throws Exception  {
	
    InputStream in = new FileInputStream(f);
		
    in.skip(startByte);
		
    byte[] data = new byte[chunkSize];
		
    in.read(data, 0, chunkSize);
		
    in.close();
		
    return data;
		

	}


}