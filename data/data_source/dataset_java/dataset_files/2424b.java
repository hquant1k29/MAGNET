public class GPTCloneBench  {

public static void main (String [] args) throws FileNotFoundException, IOException  {
	
    FileInputStream fin = new FileInputStream ("data.srt");
		
    BufferedReader reader = new BufferedReader (new InputStreamReader (fin));
		
    PrintWriter out = new PrintWriter ("newdata.srt");
		
    int i = 0;
		
    String line = reader.readLine ();
		
    while (line != null)  {
		
        if (! line.trim ().equals (""))  {
			
            out.println (line);
				
        
			}
        line = reader.readLine ();
			
    
		}
    out.close ();
		

	}


}