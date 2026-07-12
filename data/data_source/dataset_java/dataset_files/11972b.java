public class GPTCloneBench  {

public static byte[] readBytes(InputStream input) throws IOException  {
	
    byte[] data = new byte[5 * 1024];
		
    ByteArrayOutputStream output = new ByteArrayOutputStream();
		
    int bytesRead;
		
    while ((bytesRead = input.read(data)) != -1)  {
		
        output.write(data, 0, bytesRead);
			
    
		}
    return output.toByteArray();
		

	}


}