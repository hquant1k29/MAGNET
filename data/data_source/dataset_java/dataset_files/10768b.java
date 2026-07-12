public class GPTCloneBench  {

public static void copyFolder(Path src, Path dest) throws IOException  {
	
    Files.walk(src).parallel().forEach(originalPath ->  {
		
        try  {
			
            Files.copy(originalPath, dest.resolve(src.relativize(originalPath)),
                    StandardCopyOption.REPLACE_EXISTING);
				
        
			} catch (IOException e)  {
			
            throw new RuntimeException(e);
				
        
			}
    
		});
		

	}


}