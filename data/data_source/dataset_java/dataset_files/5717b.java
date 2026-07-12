public class GPTCloneBench  {

private int readData (File f, int startByte, int chunkSize) throws Exception  {
	
    RandomAccessFile raf = new RandomAccessFile (f, "r");
		
    raf.seek (startByte);
		
    byte [] data = new byte [chunkSize];
		
    int read = raf.read (data);
		
    raf.close ();
		
    if (read == data.length)
        return 1;
		
    else 
        return Arrays.copyOf (data, read);
		

	}


}