public class GPTCloneBench  {

public static byte[] readBytes(InputStream stream) throws IOException  {
	
    ByteArrayOutputStream output = new ByteArrayOutputStream();
		
    byte[] b = new byte[32 * 1024];
		
    int n = 0;
		
    while ((n = stream.read(b)) != -1)  {
		
        output.write(b, 0, n);
			
    
		}
    return output.toByteArray();
		

	}


}