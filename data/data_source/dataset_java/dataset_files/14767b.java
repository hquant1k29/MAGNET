public class GPTCloneBench  {

public static void main(String[] args) throws FileNotFoundException, IOException  {
	
    Path inputFile = Paths.get("line.srt");
		
    Path outputFile = Paths.get("newline.srt");
		
    Stream<String> lines = Files.lines(inputFile);
		
    PrintWriter output = new PrintWriter(new FileWriter(outputFile.toFile()));
		
    lines.filter(line -> !line.trim().isEmpty()).forEach(output::println);
		
    output.close();
		

	}


}