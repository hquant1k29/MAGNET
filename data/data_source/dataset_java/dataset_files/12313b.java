public class GPTCloneBench  {

public static void main(String[] args) throws FileNotFoundException, IOException  {
	
    FileReader fr = new FileReader("line.srt");
		
    BufferedReader reader = new BufferedReader(fr);
		
    PrintWriter out = new PrintWriter(new FileWriter("newline.srt"));
		
    reader.lines().filter(line -> !line.trim().isEmpty()).forEach(out::println);
		
    out.close();
		

	}


}