public class GPTCloneBench  {

	public void copyFolder (File src, File dest) throws IOException  {
	
    Path srcPath = src.toPath ();
		
    Path destPath = dest.toPath ();
		
    try (DirectoryStream<Path> stream = Files.newDirectoryStream(srcPath))  {
		
        for (Path f : stream)  {
			
            Path destFile = destPath.resolve(srcPath.relativize(f));
				
            if (Files.isDirectory(f))  {
				
                Files.createDirectories(destFile);
					
            
				} else  {
				
                Files.copy(f, destFile);
					
            
				}
        
			}   
    
		}

	}


}