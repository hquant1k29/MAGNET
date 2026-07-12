public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    try (FileReader fr = new FileReader("file.txt");
		
         BufferedReader reader = new BufferedReader(fr))  {
		
        String line;
			
        while ((line = reader.readLine()) != null)  {
			
            System.out.println(line);
				
        
			}
    
		} catch (IOException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}