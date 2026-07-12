public class GPTCloneBench  {

    private byte [] readData (File f, int startByte, int chunkSize) throws Exception  {
	
  FileChannel fc = new RandomAccessFile(f, "r").getChannel();
		
  ByteBuffer bb = ByteBuffer.allocate(chunkSize);
		
  int numBytesRead = fc.read(bb,  startByte);
		
  fc.close();
		
  return readBytes(bb, numBytesRead);
		

	}


}