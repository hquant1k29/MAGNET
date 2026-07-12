public class GPTCloneBench  {

public static byte[] readBytes(InputStream input) throws IOException  {
	
    byte[] data = new byte[input.available()];
		
    input.read(data);
		
    return data;
		

	}


}