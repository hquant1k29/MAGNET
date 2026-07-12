public class GPTCloneBench  {

 public static void main (String [] args) throws FileNotFoundException, IOException  {
	
    Scanner fin = new Scanner (new File ("line.srt"));
		
    PrintWriter out = new PrintWriter (new File ("newline.srt"));
		
    
    while (fin.hasNextLine())  {
		
        String line = fin.nextLine();
			
        if (!line.trim().equals(""))  {
			
            out.println(line);
				
        
			}
     
		}
    
    fin.close();
		
    out.close();
		

	}


}