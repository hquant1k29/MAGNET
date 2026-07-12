public class GPTCloneBench  {

public static int countLines(File input) throws IOException  {
	
    int count = (int) Files.lines(input.toPath(), StandardCharsets.UTF_8).count();
		
    return count;
		

	}


}