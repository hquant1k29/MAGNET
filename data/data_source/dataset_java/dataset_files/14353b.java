public class GPTCloneBench  {

 public static int countLines(File input) throws IOException  {
	
    List<String> lines = Files.readAllLines(input.toPath());
		
    return lines.size();
		

	}


}