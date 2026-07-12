public class GPTCloneBench  {

public static byte[] readBytes(InputStream inputStream) throws IOException  {
	
    BufferedInputStream buf = new BufferedInputStream(inputStream);
		
    InputStreamReader reader = new InputStreamReader(buf);
		
    String strVal = IOUtils.toString(reader);
		
    return strVal.getBytes();
		

	}


}