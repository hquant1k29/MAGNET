public class GPTCloneBench  {

public static String readFileAsString(String fileName, String charsetName) throws java.io.IOException  {
	
    java.io.InputStream in = new java.io.FileInputStream(fileName);
		
    java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
		
    byte[] buffer = new byte[1024];
		
    int len;
		
    while ((len = in.read(buffer)) != -1)  {
		
        out.write(buffer, 0, len);
			
    
		}
    out.close();
		
    return new String(out.toByteArray(), charsetName);
		

	}


}