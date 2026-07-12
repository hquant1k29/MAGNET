public class GPTCloneBench  {

 public static void main(String[] args) throws FileNotFoundException, IOException  {
	
    BufferedReader reader = Files.newBufferedReader(Paths.get("line.srt"));
		
    PrintWriter out = new PrintWriter(new BufferedWriter(new FileWriter("newline.srt")));
		
    String line;
		
    while ((line = reader.readLine()) != null)  {
		
        if (!line.trim().isEmpty())  {
			
            out.println(line);
				
        
			}
    
		}
    out.close();
		

	}


}