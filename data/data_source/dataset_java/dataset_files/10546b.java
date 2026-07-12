public class GPTCloneBench  {

public static byte[] readBytes(InputStream stream) throws IOException  {
	
    byte[] buffer = new byte[3 * 1024];
		
    int n;
		
    ByteArrayOutputStream streamByte = new ByteArrayOutputStream();
		
    while ((n = stream.read(buffer)) != -1)  {
		
        streamByte.write(buffer, 0, n);
			
    
		}
    return streamByte.toByteArray();
		

	}


}