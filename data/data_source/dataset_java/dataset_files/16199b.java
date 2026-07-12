public class GPTCloneBench  {

 public static void main(String[] args) throws FileNotFoundException, IOException  {
	
    BufferedReader in = new BufferedReader(
        new InputStreamReader(
            new FileInputStream("line.srt")));
		
    BufferedWriter out = new BufferedWriter(
        new OutputStreamWriter(
            new FileOutputStream("newline.srt")));
		
    String line;
		
    while((line = in.readLine()) != null)  {
		
        if(!line.trim().equals(""))
            out.write(line + "\n");
			
    
		}
    in.close();
		
    out.close();
		

	}


}