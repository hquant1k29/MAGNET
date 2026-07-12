public class GPTCloneBench  {

public void unzip()  {
	
    try (FileInputStream fis = new FileInputStream(_zipFile);
		 ZipInputStream zis = new ZipInputStream(fis))  {
		
        ZipEntry ze;
			
        while ((ze = zis.getNextEntry()) != null)  {
			
            file = new File(_location, ze.getName());
				
            if (ze.isDirectory())  {
				
                file.mkdirs();
					
            
				} else  {
				
                file.getParentFile().mkdirs();
					
                try (FileOutputStream fos = new FileOutputStream(file))  {
					
                    int len;
						
                    byte[] buffer = new byte[1024];
						
                    while ((len = zis.read(buffer)) > 0)  {
						
                        fos.write(buffer, 0, len);
							
                    
						}
                
					}
              
				}
        
			}
    
		} catch (IOException ex)  {
		
        ex.printStackTrace();
			
    
		}

	}


}