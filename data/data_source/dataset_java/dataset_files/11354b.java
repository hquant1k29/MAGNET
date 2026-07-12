public class GPTCloneBench  {

public static void main(String[] args) throws IOException  {
	
    Files.lines(Paths.get("Code.txt")).forEach(line ->  {
		
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Dest.txt", true)))  {
			
            writer.write(line);
				
            writer.newLine();
				
        
			} catch (IOException e)  {
			
            e.printStackTrace();
				
        
			}
    
		});
		

	}


}