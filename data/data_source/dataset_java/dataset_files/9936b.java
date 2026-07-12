public class GPTCloneBench  {

 public byte [] read (File file) throws IOException, FileTooBigException  {
	
    if (file.length () > MAX_FILE_SIZE)  {
		
        throw new FileTooBigException (file);
			
    
		}
    ByteArrayOutputStream out = new ByteArrayOutputStream ();
		
    try (FileInputStream in = new FileInputStream (file))  {
		
        byte [] buffer = new byte [4096];
			
        int read = 0;
			
        while ((read = in.read (buffer)) != - 1)  {
			
            out.write (buffer, 0, read);
				
        
			}
    
		}
    return out.toByteArray ();
		

	}


}