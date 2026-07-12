public class GPTCloneBench  {

public static void copyFolder(Path src, Path dest) throws IOException  {
	
    Files.walk(src).forEachOrdered(srcPath-> {
		
            try {
			
                Files.copy(srcPath, dest.resolve(src.relativize(srcPath)));
				
            
			}catch(IOException e) {
			
                throw new RuntimeException(e.getMessage(), e);
				
            
			}
    
		});
		

	}


}