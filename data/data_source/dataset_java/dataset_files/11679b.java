public class GPTCloneBench  {

public static String readFileAsString(String fileName, String charsetName) throws java.io.IOException  {
	
    java.io.InputStream is = new java.io.FileInputStream(fileName);
		
    java.nio.charset.Charset cs = java.nio.charset.Charset.forName(charsetName);
		
    java.nio.ByteBuffer bb = java.nio.ByteBuffer.wrap(java.nio.file.Files.readAllBytes(java.nio.file.Paths.get(fileName)));
		
    return cs.decode(bb).toString();
		

	}


}