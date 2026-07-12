public class GPTCloneBench  {

public void copyFolder (File src, File dest) throws IOException  {
	
    Files.walk(src.toPath())
        .forEach(p ->  {
		
            try  {
			
                Files.copy(p, dest.toPath().resolve(src.toPath().relativize(p)));
				
            
			} catch (IOException e)  {
			
                e.printStackTrace();
				
            
			}
        
		});
		

	}


}