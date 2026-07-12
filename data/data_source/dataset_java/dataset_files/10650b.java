public class GPTCloneBench  {

    private byte [] readData (String path, int startByte, int chunkSize) throws Exception  {
	
    FileChannel fc = new RandomAccessFile(new File(path), "r").getChannel();
		
    ByteBuffer buff = ByteBuffer.allocate(chunkSize);
		
    fc.position(startByte);
		
    int readSize = fc.read(buff);
		
    fc.close();
		
    if (readSize == chunkSize)  {
		
        buff.flip();
			
        return buff.array();
			
    
		}
    else  {
		
        buff.limit(readSize);
			
        byte[] data = new byte[readSize];
			
        buff.get(data);
			
        return data;
			
    
		} 

	}


}