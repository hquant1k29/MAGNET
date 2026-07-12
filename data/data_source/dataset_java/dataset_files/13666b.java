public class GPTCloneBench  {

	public static String readFileAsString (String fileName, String charsetName) throws IOException  {
	
    FileInputStream fis = new FileInputStream(fileName);
		
    ByteArrayOutputStream bos = new ByteArrayOutputStream();
		
    byte[] buf = new byte[4096];
		
    try  {
		
        for (int readNum;
			 (readNum = fis.read(buf)) != -1;
			 )  {
			
            bos.write(buf, 0, readNum);
				
        
			}
    
		} catch (IOException ex)  {
		
        throw ex;
			
    
		} finally  {
		
        fis.close();
			
    
		}
    byte[] bytes = bos.toByteArray();
		
    return charsetName != null ? new String(bytes, charsetName) : new String(bytes);
		

	}


}