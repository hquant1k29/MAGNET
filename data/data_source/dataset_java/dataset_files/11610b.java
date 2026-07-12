public class GPTCloneBench  {

private byte[] readData(File f, int startByte, int chunkSize) throws IOException  {
	
    RandomAccessFile raf = new RandomAccessFile(f, "r");
		
    byte[] data = new byte[chunkSize];
		
    raf.seek(startByte);
		
    raf.readFully(data);
		
    raf.close();
		
    return data;
		

	}


}