public class GPTCloneBench  {

public void copyFolder (File src, File dest) throws IOException  {
	
    try (Stream < Path > stream = Files.walk (src.toPath ()))  {
		
        stream.forEachOrdered (sourcePath ->  {
			
            try  {
				
                Path destPath = dest.toPath ().resolve (src.toPath ().relativize (sourcePath));
					
                Files.copy (sourcePath, destPath);
					
            
				} catch (Exception e)  {
				
                e.printStackTrace ();
					
            
				}
        
			});
			
    
		}

	}


}