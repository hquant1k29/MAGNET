public class GPTCloneBench  {

public static void main(String[] args) throws FileNotFoundException, IOException  {
	
    PrintWriter out = new PrintWriter(new FileOutputStream("newline.srt"));
		
    BufferedReader reader = new BufferedReader(new FileReader("line.srt"));
		
    String line;
		
    while ((line = reader.readLine()) != null)  {
		
        if (!line.trim().isEmpty())  {
			
            out.println(line);
				
        
			}
    
		}
    out.close();
		 

	}


}