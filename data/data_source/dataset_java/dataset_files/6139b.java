public class GPTCloneBench  {

public byte [] read (File file) throws IOException, FileTooBigException  {
	
    if (file.length () > MAX_FILE_SIZE)  {
		
        throw new FileTooBigException (file);
			
    
		} 
    InputStream bfi = new BufferedInputStream(new FileInputStream(file));
		
    ByteArrayOutputStream ous = null;
		
    try  {
		   
        ous = new ByteArrayOutputStream ();
			
        int read = 0;
			
        while ((read = bfi.read ()) != -1)  {
			
            ous.write (read);
				
        
			}
    
		} finally  {
		
        try  {
			
            if (ous != null) ous.close ();
				
        
			} catch (IOException e)  {
			
        
			}
        try  {
			
            if (bfi != null) bfi.close ();
				
        
			} catch (IOException e)  {
			
        
			}
    
		}
    return ous.toByteArray ();
		

	}


}