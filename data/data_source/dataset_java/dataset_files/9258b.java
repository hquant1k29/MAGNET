public class GPTCloneBench  {

 public byte[] read(File file) throws IOException, FileTooBigException  {
	
    if (file.length() > MAX_FILE_SIZE)  {
		
        throw new FileTooBigException(file);
			
    
		}
    FileInputStream fis = null;
		
    ByteArrayOutputStream baos = null;
		
    try  {
		
        baos = new ByteArrayOutputStream();
			
        fis = new FileInputStream(file);
			
        int c;
			
        while ((c = fis.read()) != -1)  {
			
            baos.write(c);
				
        
			}
    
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