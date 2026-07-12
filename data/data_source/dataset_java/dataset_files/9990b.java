public class GPTCloneBench  {

public static void main(String[] args) throws IOException  {
	
    Stream<String> lines = Files.lines(Paths.get("Code.txt"));
		
    Files.write(Paths.get("Dest.txt"), (Iterable<String>)lines::iterator, StandardOpenOption.APPEND);
		

	}


}