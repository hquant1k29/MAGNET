public class GPTCloneBench  {

private byte[] readData(File f, int startByte, int chunkSize) throws IOException  {
	
    RandomAccessFile raf = new RandomAccessFile(f, "r");
		
    ByteBuffer buffer = ByteBuffer.allocate(chunkSize);
		
    raf.getChannel().read(buffer, startByte);
		
    raf.close();
		
    return buffer.array();
		

	}


}