public class GPTCloneBench  {

	public void copyFolder(File src, File dest) throws IOException  {
	
    Path srcPath = src.toPath();
		
    Path destPath = dest.toPath();
		
    try (Stream<Path> stream = Files.walk (srcPath))  {
		
        stream.forEach(path ->  {
			
            try  {
				
                Files.copy(path, destPath.resolve(srcPath.relativize(path)), StandardCopyOption.REPLACE_EXISTING);
					
            
				} catch (Exception e)  {
				
                e.printStackTrace();
					
            
				}
        
			});
			
    
		}

	}


}