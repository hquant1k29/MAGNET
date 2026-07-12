public class GPTCloneBench  {

 public byte [] read (File file) throws IOException, FileTooBigException  {
	
    if (file.length () > MAX_FILE_SIZE)  {
		
        throw new FileTooBigException (file);
			
    
		}
    ByteArrayOutputStream outputStream = null;
		
    InputStream inputStream = null;
		
    try  {
		
        outputStream = new ByteArrayOutputStream ();
			
        inputStream = new FileInputStream (file);
			
        int b;
			
        while((b = inputStream.read ()) != -1)  {
			
            outputStream.write (b);
				
        
			}
    
		} finally  {
		
        if (outputStream != null)
            outputStream.close ();
			
        if (inputStream != null)
            inputStream.close ();
			
    
		}
    return outputStream.toByteArray ();
		

	}


}