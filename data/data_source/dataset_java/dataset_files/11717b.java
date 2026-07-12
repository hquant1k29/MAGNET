public class GPTCloneBench  {

public static void main(String[] args) throws IOException  {
	
    Charset charset = StandardCharsets.UTF_8;
		
    Path source = Paths.get("Code.txt");
		
    Path target = Paths.get("Dest.txt");
		
    List<String> lines = Files.readAllLines(source, charset);
		
    Files.write(target, lines, charset, StandardOpenOption.APPEND);
		

	}


}