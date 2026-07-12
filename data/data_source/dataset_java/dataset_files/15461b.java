public class GPTCloneBench  {

public void unzip()  {
	
     try (ZipInputStream zin = new ZipInputStream(new FileInputStream(_zipFile)))  {
		
         ZipEntry ze;
			
         while ((ze = zin.getNextEntry()) != null)  {
			
             try (BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(new File(_location, ze.getName()))))  {
				
                 for (int c = zin.read();
					 c != -1;
					 c = zin.read())  {
					
                     bos.write(c);
						
                 
					}
             
				}
         
			}
     
		} catch (IOException ex)  {
		
         ex.printStackTrace();
			
     
		}

	}


}