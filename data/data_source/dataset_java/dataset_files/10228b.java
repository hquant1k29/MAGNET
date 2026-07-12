public class GPTCloneBench  {

public static String readFileAsString(String fileName, String charsetName) throws java.io.IOException  {
	
    java.io.InputStream stream = new java.io.FileInputStream(fileName);
		
    java.util.Scanner s = new java.util.Scanner(stream, charsetName).useDelimiter("\\A");
		
    return s.hasNext() ? s.next() : "";
		

	}


}