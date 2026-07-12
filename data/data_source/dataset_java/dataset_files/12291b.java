public class GPTCloneBench  {

public static byte[] readBytes(InputStream inputStream) throws IOException  {
	
    int length = inputStream.available();
		
    byte[] array = new byte[length];
		
    inputStream.read(array, 0, length);
		
    return array;
		

	}


}