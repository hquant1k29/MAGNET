public class GPTCloneBench  {

public void unzip()  {
	
    try  {
		
        java.util.zip.ZipFile file = new java.util.zip.ZipFile(_zipFile);
			
        FileSystem fileSystem = FileSystems.getDefault();
			//using the default file system
        Enumeration<? extends java.util.zip.ZipEntry> entries = file.entries();
			        String uncompressedDirectory = _location;
			
        Files.createDirectory(fileSystem.getPath(uncompressedDirectory));
			        while (entries.hasMoreElements())  {
			
            java.util.zip.ZipEntry entry = entries.nextElement();
				
            if (entry.isDirectory())  {
				
                Files.createDirectories(fileSystem.getPath(uncompressedDirectory + "/" + entry.getName()));
					
            
				} else  {
				
                InputStream is = file.getInputStream(entry);
					
                String uncompressedFileName = uncompressedDirectory + "/" + entry.getName();
					
                Files.copy(is, fileSystem.getPath(uncompressedFileName), java.nio.file.StandardCopyOption.REPLACE_EXISTING);
					
            
				}
        
			}
    
		} catch(IOException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}