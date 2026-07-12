public class GPTCloneBench  {

public static void main(String[] args) throws FileNotFoundException, IOException  {
	
    Scanner input = new Scanner(new File("line.srt"));
		
    PrintWriter out = new PrintWriter("newline.srt");
		
    while (input.hasNextLine())  {
		
        String line = input.nextLine();
			
        if (!line.trim().isEmpty())  {
			
            out.println(line);
				
        
			}
    
		}
    out.close();
		

	}


}