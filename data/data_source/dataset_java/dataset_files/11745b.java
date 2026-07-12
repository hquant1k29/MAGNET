public class GPTCloneBench  {

public static int countLines(File input) throws IOException  {
	
    return (int) Files.lines(Paths.get(input.toURI())).count();
		

	}


}