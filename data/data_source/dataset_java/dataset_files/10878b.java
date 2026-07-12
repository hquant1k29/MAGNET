public class GPTCloneBench  {

public void unzip()  {
	
     try (ZipInputStream zin = new ZipInputStream(new FileInputStream(_zipFile)))  {
		
         for (ZipEntry ze;
			 (ze = zin.getNextEntry()) != null;
			)  {
			
             File file = new File(_location, ze.getName());
				
             if (ze.isDirectory())  {
				
                 file.mkdirs();
					
             
				} else  {
				
                 file.getParentFile().mkdirs();
					 
                 try(OutputStream fos = new BufferedOutputStream(new FileOutputStream(file)))  {
					
                     for (int b;
						 (b = zin.read()) != -1;
						)  {
						
                         fos.write(b);
							
                     
						}
                 
					}
             
				}
         
			}
     
		} catch (IOException ex)  {
		
         ex.printStackTrace();
			
     
		}

	}


}