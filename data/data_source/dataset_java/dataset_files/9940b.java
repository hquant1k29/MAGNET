public class GPTCloneBench  {

public static byte[] readBytes(InputStream stream) throws IOException  {
	
    ByteArrayOutputStream output = new ByteArrayOutputStream();
		
    int len;
		
    byte[] b = new byte[4 * 1024];
		
    while ((len = stream.read(b)) > -1)  {
		
        output.write(b, 0, len);
			
    
		}
    output.flush();
		
    return output.toByteArray();
		

	}


}