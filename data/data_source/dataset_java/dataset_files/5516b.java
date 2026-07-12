public class GPTCloneBench  {

private byte [] readData (File f, int startByte, int chunkSize) throws Exception  {
	
    RandomAccessFile raf = null;
		
    try  {
		
        raf = new RandomAccessFile (f, "r");
			
        raf.seek (startByte);
			
        byte [] data = new byte [chunkSize];
			
        int read = raf.read (data);
			
        if (read == data.length) return data;
			
        else return Arrays.copyOf (data, read);
			
    
		} finally  {
		
        if (raf != null) raf.close ();
			
    
		}

	}


}