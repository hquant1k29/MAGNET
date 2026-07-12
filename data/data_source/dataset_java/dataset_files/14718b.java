public class GPTCloneBench  {

public static void main(String[] args) throws FileNotFoundException, IOException  {
	
    List<String> lines = Files.readAllLines(Paths.get("line.srt")).stream().filter(line -> !line.trim().isEmpty()).collect(Collectors.toList());
		
    Files.write(Paths.get("newline.srt"), lines);
		

	}


}