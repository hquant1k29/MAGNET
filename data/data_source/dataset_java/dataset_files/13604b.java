public class GPTCloneBench  {

public static void main(String[] args) throws FileNotFoundException, IOException  {
	
    BufferedReader reader = new BufferedReader(new FileReader("line.srt"));
		
    BufferedWriter out = new BufferedWriter(new FileWriter("newline.srt"));
		
    String line;
		
    while ((line = reader.readLine()) != null)  {
		
        if (!line.trim().isEmpty())  {
			
            out.write(line);
				
            out.newLine();
				
        
			}
    
		}
    out.close();
		

	}


}