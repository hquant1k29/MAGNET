public class GPTCloneBench  {

 public static void main (String [] args) throws IOException  {
	
    LineNumberReader in = new LineNumberReader(
        new FileReader("line.srt"));
		
    PrintWriter out = new PrintWriter("newline.srt");
		    String line;
		
    while ((line = in.readLine()) != null)  {
		
      if (!line.trim().equals(""))
        out.println(line);
			
    
		}
    in.close();
		
    out.close();
		

	}


}