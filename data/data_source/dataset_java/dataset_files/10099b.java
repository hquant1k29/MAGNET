public class GPTCloneBench  {

public static void main(String[] args) throws FileNotFoundException, IOException  {
	
    Stream<String> lines = Files.lines(Paths.get("line.srt"));
		
    Files.write(Paths.get("newline.srt"), (Iterable<String>)lines.filter(str -> !str.trim().isEmpty())::iterator);
		

	}


}