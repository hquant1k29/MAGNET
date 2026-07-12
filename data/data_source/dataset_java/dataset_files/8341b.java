public class GPTCloneBench  {

 public static void main(String[] args) throws FileNotFoundException, IOException
 {
	
    FileInputStream in = new FileInputStream("line.srt");
		
    BufferedReader reader = new BufferedReader(new InputStreamReader(in));
		
 
    FileOutputStream out = new FileOutputStream("newline.srt");
		
    BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(out));
		
 
    String line;
		
    while((line = reader.readLine()) != null)  {
		
        if(!line.trim().equals(""))  {
			
            writer.write(line + "\n");
				
        
			}
    
		}
 
    reader.close();
		
    writer.close();
		

	}


}