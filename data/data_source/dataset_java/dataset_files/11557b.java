public class GPTCloneBench  {

   private byte [] readData (File f, int startByte, int chunkSize) throws Exception  {
	
  SeekableByteChannel sbc = Files.newByteChannel(f.toPath(), EnumSet.of(StandardOpenOption.READ));
		
  byte data[] = new byte[(int)f.length()];
		
  sbc.position(startByte);
		
  sbc.read(ByteBuffer.wrap(data, 0, chunkSize));
		
  sbc.close();
		
  return data;
		

	}


}