public class GPTCloneBench  {

    private byte [] readData (File f, int startByte, int chunkSize) throws Exception  {
	
    FileInputStream fis = new FileInputStream(f);
		
    int position = (int)startByte;
		
    ByteArrayOutputStream baos = new ByteArrayOutputStream();
		
    int size = (int)(f.length() - startByte);
		
    int readSize;
		
    size = Math.min(size, chunkSize);
		
    byte[] buff = new byte[size];
		
    while ( (readSize = fis.read(buff, position, size)) != -1 )  {
		
    baos.write(buff, 0, readSize);
			
    size -= readSize;
			
    position += readSize;
			
    if ( size <= 0 ) break;
			
    
		}
    fis.close();
		
    return baos.toByteArray();
		

	}


}