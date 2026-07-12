public class GPTCloneBench  {

 public static void main (String [] args)  {
	 
   BufferedReader br = new BufferedReader(new FileReader("file.txt"));
		 
   final int CHARS_PER_PAGE = 5000;
		
   String line;
		
   StringBuilder output = new StringBuilder(CHARS_PER_PAGE);
		
   try  {
		 
      while((line = br.readLine()) != null)  {
			  
         output.append(line);
				 
      
			}
   
		} catch (IOException ignore)  {
		 
		} 
   String text = output.toString();
		
   System.out.println(text);
		 

	} 


}