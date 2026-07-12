public class GPTCloneBench  {

public byte [] read (File file) throws IOException, FileTooBigException  {
	
    if (file.length () > MAX_FILE_SIZE)  {
		
        throw new FileTooBigException (file);
			
    
		} 
    FileChannel fc = null;
		
    ByteBuffer bb = null;
		 
    ByteArrayOutputStream ous = null;
		
    try  {
		   
        ous = new ByteArrayOutputStream ();
			
        fc = new FileInputStream(file).getChannel();
			 
        bb = ByteBuffer.allocate(1024);
			 
        int read = 0;
			
        while ((read = fc.read(bb)) != -1)  {
			 
            ous.write (bb.array(), 0, read);
				
            bb.clear();
				
        
			}
    
		} finally  {
		
        try  {
			
            if (ous != null) ous.close ();
				
        
			} catch (IOException e)  {
			
        
			}
        try  {
			
            if (fc != null) fc.close ();
				
        
			} catch (IOException e)  {
			
        
			}
    
		}
    return ous.toByteArray ();
		

	}


}