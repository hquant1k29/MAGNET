public class GPTCloneBench  {

public void unzip() throws IOException  {
	
    try (ZipInputStream zin = new ZipInputStream(new FileInputStream(_zipFile)))  {
		
        ZipEntry ze = null;
			
        while ((ze = zin.getNextEntry()) != null)  {
			
            System.out.println("Unzipping: " + ze.getName());
				
            if (ze.isDirectory())  {
				
                Files.createDirectories(Paths.get(_location + ze.getName()));
					
            
				} else  {
				
                Files.copy(zin, Paths.get(_location + ze.getName()), StandardCopyOption.REPLACE_EXISTING);
					
            
				}
        
			}
    
		}

	}


}