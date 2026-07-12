public class GPTCloneBench  {

public static String readFileAsString(String fileName, String charsetName) throws java.io.IOException  {
	
    java.nio.file.Path path = java.nio.file.Paths.get(fileName);
		
    byte[] bytes = java.nio.file.Files.readAllBytes(path);
		
    return new String(bytes, charsetName);
		

	}


}