public class GPTCloneBench  {

private byte[] readData(File f, int startByte, int chunkSize) throws Exception  {
	
    try (RandomAccessFile raf = new RandomAccessFile(f, "r"))  {
		
        byte[] data = new byte[chunkSize];
			
        raf.seek(startByte);
			
        int read = raf.read(data, 0, chunkSize);
			
        return read == data.length ? data : Arrays.copyOf(data, read);
			
    
		}

	}


}