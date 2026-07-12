public class GPTCloneBench  {

public static String readFileAsString(String fileName, String charsetName) throws java.io.IOException  {
	
    java.io.BufferedReader br = java.nio.file.Files.newBufferedReader(java.nio.file.Paths.get(fileName), java.nio.charset.Charset.forName(charsetName));
		
    return br.lines().collect(java.util.stream.Collectors.joining(java.lang.System.lineSeparator()));
		

	}


}