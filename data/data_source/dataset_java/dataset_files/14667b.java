public class GPTCloneBench  {

 public static String readFileAsString(String fileName, String charsetName) throws IOException  {
	
    java.io.InputStream is = new java.io.FileInputStream (fileName);
		
    int bufferSize = 4096;
		
    byte[] buffer = new byte[bufferSize];
		
    String result = "";
		
    while(is.available() > 0)  {
		
        int size = Math.min(is.available(), bufferSize);
			
        is.read(buffer, 0, size);
			
        result += new String(buffer, 0, size, charsetName);
			
    
		}    return result;
		

	}


}