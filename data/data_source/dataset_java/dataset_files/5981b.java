public class GPTCloneBench  {

public static void pack (String sourceDirPath, String zipFilePath) throws IOException  {
	
    Path p = Files.createFile (Paths.get (zipFilePath));
		
    Path pp = Paths.get (sourceDirPath);
		
    try (ZipOutputStream zs = new ZipOutputStream (Files.newOutputStream (p));
		 Iterable < Path > paths = () -> Files.walk (pp).iterator ())  {
		
        paths.forEach (path ->  {
			
            try  {
				
                if (! Files.isDirectory (path))  {
					
                    ZipEntry zipEntry = new ZipEntry (pp.relativize (path).toString ());
						
                    zs.putNextEntry (zipEntry);
						
                    Files.copy (path, zs);
						
                    zs.closeEntry ();
						
                
					}  
            
				} catch (IOException e)  {
				
                System.err.println (e);
					
            
				}
        
			});
			
    
		}

	}


}