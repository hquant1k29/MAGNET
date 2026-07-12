public class GPTCloneBench  {

    private byte [] readData (File f, int startByte, int chunkSize) throws Exception  {
	
    ByteArrayOutputStream baos = new ByteArrayOutputStream();
		
    FileInputStream fis = new FileInputStream(f);
		
    fis.skip(startByte);
		
    int size = (int)(f.length() - startByte);
		
    int readSize;
		
    size = Math.min(size, chunkSize);
		
    byte[] buff = new byte[size];
		
    while ( (readSize = fis.read(buff)) != -1 )  {
		
    baos.write(buff, 0, readSize);
			
    size -= readSize;
			
    if ( size <= 0 ) break;
			
    
		}
    fis.close();
		
    return baos.toByteArray();
		

	}


}