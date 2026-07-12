public class GPTCloneBench  {

 public static void main (String[] args) throws IOException  {
	
    File lineFile = new File("line.srt");
		
    BufferedReader reader = new BufferedReader(new FileReader(lineFile));
		
    FileWriter fw = new FileWriter("newline.srt");
		
    BufferedWriter bw = new BufferedWriter(fw);
		    String line = reader.readLine();
		
    while (line != null)  {
		
        if(!line.trim().equals(""))  {
			
            bw.write(line);
				
            bw.newLine();
				
        
			}
        line = reader.readLine();
			
    
		}
    reader.close();
		
    bw.close();
		

	}


}