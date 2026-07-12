public class GPTCloneBench  {

public static byte[] readBytes(InputStream stream) throws IOException  {
	
    BufferedInputStream bfs = new BufferedInputStream(stream);
		
    ByteArrayOutputStream output_stream = new ByteArrayOutputStream();
		
    int singleByte = 0;
		
    while ((singleByte = bfs.read()) != -1)  {
		
        output_stream.write(singleByte);
			
    
		}
    byte[] result = output_stream.toByteArray();
		
    return result;
		

	}


}