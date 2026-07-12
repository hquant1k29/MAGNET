public class GPTCloneBench  {

public static String readFileAsString(String fileName, String charsetName) throws java.io.IOException  {
	
    java.io.File file = new java.io.File(fileName);
		
    char[] buffer = new char[(int) file.length()];
		
    java.io.FileReader reader = new java.io.FileReader(file);
		
    reader.read(buffer);
		
    return new String(buffer);
		

	}


}