public class GPTCloneBench  {

 public static void main(String[] args) 
 {
	 
    Path path = Paths.get("file.txt");
		 
    final int CHARS_PER_PAGE = 5000;
		 
    final byte[] buffer = new byte[CHARS_PER_PAGE];
		 
    StringBuilder output = new StringBuilder(CHARS_PER_PAGE);
		 
    try 
     {
		 
        InputStream is = Files.newInputStream(path);
			 
        BufferedReader br = new 
        BufferedReader(new InputStreamReader(is));
			 
        String line = null;
			 
        while ((line = br.readLine()) != null)  
         {
			 
            output.append(line);
				 
        
			} 
    
		} 
    catch (IOException ioe) 
     {
		 
        System.out.println("Exception ");
			 
    
		} 
    String text = output.toString();
		  
    System.out.println(text);
		 

	} 


}