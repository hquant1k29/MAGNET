public class GPTCloneBench  {

public void unzip()  {
	
    try  {
		
        ZipFile zipFile = new ZipFile(_zipFile);
			
        zipFile.stream().forEach(ze ->  {
			
            System.out.println("Unzipping: " + ze.getName());
				
            Path path = Paths.get(_location, ze.getName());
				
            if (ze.isDirectory())  {
				
                try  {
					
                    Files.createDirectories(path);
						
                
					} catch (IOException e)  {
					
                    e.printStackTrace();
						
                
					}
            
				} else  {
				
                try (InputStream is = zipFile.getInputStream(ze))  {
					
                    Files.copy(is, path, StandardCopyOption.REPLACE_EXISTING);
						
                
					} catch (IOException e)  {
					
                    e.printStackTrace();
						
                
					}
            
				}
        
			});
			
    
		} catch (IOException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}