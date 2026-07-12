public class GPTCloneBench  {

 public byte [] read (File file) throws IOException, FileTooBigException  {
	
    if (file.length () > MAX_FILE_SIZE)  {
		
        throw new FileTooBigException (file);
			
    
		}
    ByteArrayOutputStream bos = new ByteArrayOutputStream ();
		
    try (InputStream is = new FileInputStream (file))  {
		
        byte [] buffer = new byte [4096];
			
        int read = 0;
			
        while ((read = is.read (buffer)) != - 1)  {
			
            bos.write (buffer, 0, read);
				
        
			}
    
		}
    return bos.toByteArray ();
		

	}


}