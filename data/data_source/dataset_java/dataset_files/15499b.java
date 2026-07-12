public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String testString = "This is the test data.";
		
    byte[] dataToCompress = testString.getBytes();
		
    Path path = Paths.get("zip_file.gz");
		
    try (OutputStream os = Files.newOutputStream(path);
		
         GZIPOutputStream gos = new GZIPOutputStream(new BufferedOutputStream(os));
		
         BufferedInputStream bis = new BufferedInputStream(new ByteArrayInputStream(dataToCompress)))  {
		
        byte[] buffer = new byte[1024];
			
        int read = 0;
			
        while ((read = bis.read(buffer)) != -1)  {
			
            gos.write(buffer, 0, read);
				
        
			}
    
		} catch (IOException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}