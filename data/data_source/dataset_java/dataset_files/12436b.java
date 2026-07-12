public class GPTCloneBench  {

 public static void main (String[] args)  {
	
    Path path = Paths.get("file.txt");
		
    Charset charset = Charset.forName("US-ASCII");
		
    final int CHARS_PER_PAGE = 5000;
		
    final byte[] buffer = new byte[CHARS_PER_PAGE];
		
    StringBuilder output = new StringBuilder(CHARS_PER_PAGE);
		
    try (BufferedReader br = Files.newBufferedReader(path, charset))  {
		
        String line = null;
			
        while ((line = br.readLine()) != null)  {
			
            output.append(line);
				
        
			}
    
		} catch (IOException x)  {
		
        System.err.format("IOException: %s%n", x);
			
    
		}
    String text = output.toString();
		 
    System.out.println(text);
		

	}


}