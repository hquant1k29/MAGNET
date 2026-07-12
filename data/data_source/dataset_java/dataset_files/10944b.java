public class GPTCloneBench  {

public static void main(String[] args) throws FileNotFoundException, IOException  {
	
    FileInputStream fin = new FileInputStream("line.srt");
		
    BufferedReader reader = new BufferedReader(new InputStreamReader(fin));
		
    FileWriter out = new FileWriter("newline.srt");
		
    String line;
		
    while ((line = reader.readLine()) != null)  {
		
        if (!line.trim().isEmpty())  {
			
            out.write(line + "\n");
				
        
			}
    
		}
    out.close();
		

	}


}