public class GPTCloneBench  {

 public static void main (String [] args) throws IOException  {
	
    BufferedReader reader = new BufferedReader(new InputStreamReader(
        new FileInputStream("line.srt")
    ));
		
    BufferedWriter writer = new BufferedWriter(new FileWriter("newline.srt"));
		
    
    String line;
		
    while ((line = reader.readLine()) != null)  {
		
        if(!line.trim().equals(""))  {
			
            writer.write(line);
				
            writer.newLine();
				
        
			}
    
		}
    reader.close();
		
    writer.close();
		

	}


}