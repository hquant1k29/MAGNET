public class GPTCloneBench  {

public void unzip()  {
	
    try  {
		
        ZipFile zipFile = new ZipFile(_zipFile);
			 
        FileSystem fileSystem = FileSystems.getDefault();
			//using the default file system
        Enumeration<? extends ZipEntry> entries = zipFile.entries();
			
        String uncompressedDirectory = _location;
			
        Files.createDirectory(fileSystem.getPath(uncompressedDirectory));
			
        while (entries.hasMoreElements())  {
			 
            ZipEntry entry = entries.nextElement();
				 
            if (entry.isDirectory())  {
				 
                Files.createDirectories(fileSystem.getPath(uncompressedDirectory + entry.getName()));
					//If directory then create it 
            
				} else  {
				
                InputStream is = zipFile.getInputStream(entry);
					 
                BufferedInputStream bis = new BufferedInputStream(is);
					
                String uncompressedFileName = uncompressedDirectory + entry.getName();
					 
                Path uncompressedFilePath = fileSystem.getPath(uncompressedFileName);
					 
                Files.createFile(uncompressedFilePath);
					 
                try (FileOutputStream fileOutput = new FileOutputStream(uncompressedFilePath.toFile()))  {
					 
                    while (bis.available() > 0)  {
						 
                        fileOutput.write(bis.read());
							 
                    
						} 
                
					} 
            
				} 
        
			}
    
		} catch(IOException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}