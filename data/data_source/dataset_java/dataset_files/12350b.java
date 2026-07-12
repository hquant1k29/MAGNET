public class GPTCloneBench  {

 public static void main (String [] args) throws IOException  {
	
    BufferedReader br = new BufferedReader(new FileReader("file.txt"));
		
    StringBuilder output = new StringBuilder ();
		
    String line;
		
    while ((line = br.readLine()) != null)  {
		
        output.append(line);
			
    
		}
    String text = output.toString ();
		
    System.out.println (text);
		

	}


}