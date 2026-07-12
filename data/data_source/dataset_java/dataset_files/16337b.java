public class GPTCloneBench  {

private byte[] readData(File f, int startByte, int chunkSize) throws Exception  {
	
    DataInputStream dis = new DataInputStream(new FileInputStream(f));
		
    dis.skipBytes(startByte);
		
    byte[] data = new byte[chunkSize];
		
    dis.readFully(data);
		
    dis.close();
		
    return data;
		

	}


}