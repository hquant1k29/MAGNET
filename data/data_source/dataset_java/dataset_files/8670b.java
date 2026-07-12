public class GPTCloneBench  {

    private byte [] readData (File file, int startByte, int chunkSize) throws Exception  {
	
    DataInputStream dis = new DataInputStream(new FileInputStream(file));
		
    dis.skipBytes(startByte);
		
    byte[] buff = new byte[chunkSize];
		
    int readSize = dis.read(buff);
		
    dis.close();
		
    if(readSize == chunkSize)
        return buff;
		
    else 
        return Arrays.copyOf(buff, readSize);
		

	}


}