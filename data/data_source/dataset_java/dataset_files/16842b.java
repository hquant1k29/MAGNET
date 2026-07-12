public class GPTCloneBench  {

public static void main(String[] args) throws IOException  {
	
    BufferedReader reader = new BufferedReader(new FileReader("Code.txt"));
		
    PrintWriter writer = new PrintWriter(new FileWriter("Dest.txt", true));
		
    reader.lines().forEach(writer::println);
		
    reader.close();
		
    writer.close();
		

	}


}