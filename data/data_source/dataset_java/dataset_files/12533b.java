public class GPTCloneBench  {

public static byte[] readBytes(InputStream input) throws IOException  {
	
    byte[] data = new byte[2048];
		
    ByteArrayOutputStream output = new ByteArrayOutputStream();
		
    int count;
		
    while ((count = input.read(data)) != -1)  {
		
        output.write(data, 0, count);
			
    
		}
    return output.toByteArray();
		

	}


}