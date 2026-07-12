public class GPTCloneBench  {

public void unzip()  {
	
    try (ZipFile zipFile = new ZipFile(_zipFile))  {
		
        Enumeration<? extends ZipEntry> entries = zipFile.entries();
			
        while (entries.hasMoreElements())  {
			
            ZipEntry ze = entries.nextElement();
				
            System.out.println("Unzipping: " + ze.getName());
				
            File file = new File(_location + File.separator + ze.getName());
				
            if (ze.isDirectory())  {
				
                file.mkdirs();
					
            
				} else  {
				
                new File(file.getParent()).mkdirs();
					
                try (InputStream is = zipFile.getInputStream(ze);
					 OutputStream os = new FileOutputStream(file))  {
					
                    byte[] buffer = new byte[1024];
						
                    int length;
						
                    while ((length = is.read(buffer)) >= 0)  {
						
                        os.write(buffer, 0, length);
							
                    
						}
                
					}
            
				}
        
			}
    
		} catch (IOException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}