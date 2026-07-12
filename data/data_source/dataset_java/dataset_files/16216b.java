public class GPTCloneBench  {

public static void main(String[] args) throws IOException  {
	
    Files.write(Paths.get("Dest.txt"), Files.readAllLines(Paths.get("Code.txt")), StandardOpenOption.APPEND);
		

	}


}