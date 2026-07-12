public class GPTCloneBench  {

private byte[] readData(File f, int startByte, int chunkSize) throws Exception  {
	
    FileChannel fc = FileChannel.open(f.toPath(), StandardOpenOption.READ);
		
    ByteBuffer bb = ByteBuffer.allocate(chunkSize);
		
    fc.position(startByte);
		
    fc.read(bb);
		
    fc.close();
		
    return bb.array();
		

	}


}