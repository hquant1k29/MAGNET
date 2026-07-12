public class GPTCloneBench  {

public static void main (String [] args) throws FileNotFoundException, IOException  {
	
    FileInputStream fin = new FileInputStream ("line.srt");
		
    BufferedReader reader = new Reader (new InputStreamReader (fin));
		
    PrintWriter out = new PrintWriter ("newline.srt");
		
    int i = 0;
		
    String curLine = reader.readLine ();
		
    while (curLine != null)  {
		
        if (! curLine.trim ().equals (""))  {
			
            out.println (curLine);
				
        
			}
        curLine = reader.readLine ();
			
    
		}
    out.close ();
		

	}


}