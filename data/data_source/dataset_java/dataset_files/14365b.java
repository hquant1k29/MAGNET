public class GPTCloneBench  {

public static String readFileAsString(String fileName, String charsetName) throws java.io.IOException  {
	
    return new String(java.nio.file.Files.readAllBytes(java.nio.file.Paths.get(fileName)), java.nio.charset.StandardCharsets.UTF_8);
		

	}


}