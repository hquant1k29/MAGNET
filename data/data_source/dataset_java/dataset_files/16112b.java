public class GPTCloneBench  {

public static byte[] readBytes(InputStream stream) throws IOException  {
	
    byte[] buffer = new byte[stream.available()];
		
    stream.read(buffer);
		
    return buffer;
		

	}


}