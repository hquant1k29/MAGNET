public class GPTCloneBench  {

 public byte[] read(File file) throws IOException, FileTooBigException  {
	
    if (file.length() > MAX_FILE_SIZE)  {
		
        throw new FileTooBigException(file);
			
    
		}
    FileInputStream fis = null;
		
    ByteArrayOutputStream baos = null;
		
    byte[] buffer = new byte[4096];
		
    int read = 0;
		
    try  {
		
        fis = new FileInputStream(file);
			
        baos = new ByteArrayOutputStream();
			
 
        while ((read = fis.read(buffer)) > 0)  {
			
            baos.write(buffer, 0, read);
				
        
			}
    
		} catch (IOException e)  {
		
        e.printStackTrace();
			
    
		} finally  {
		
        if (fis != null)  {
			
            try  {
				
                fis.close();
					
            
				} catch (IOException e)  {
				
            
				}
        
			}
        if (baos != null)  {
			
            try  {
				
                baos.close();
					
            
				} catch (IOException e)  {
				
            
				}
        
			}
    
		}
    return baos.toByteArray();
		

	}


}