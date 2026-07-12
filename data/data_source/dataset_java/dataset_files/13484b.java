public class GPTCloneBench  {

public void unzip()  {
	
    try  {
		
        final ZipFile zipFile = new ZipFile(_zipFile);
			
        final Enumeration<? extends ZipEntry> entries = zipFile.entries();
			
        while (entries.hasMoreElements())  {
			
            final ZipEntry entry = entries.nextElement();
				
            System.out.println("Unzipping: " + entry.getName());
				
            try (InputStream stream = zipFile.getInputStream(entry))  {
				
                Files.copy(stream, Paths.get(_location, entry.getName()), StandardCopyOption.REPLACE_EXISTING);
					
            
				}
        
			}
    
		} catch(IOException ex)  {
		
        System.err.println("An error occured while unzipping file." + ex);
			
    
		}

	}


}