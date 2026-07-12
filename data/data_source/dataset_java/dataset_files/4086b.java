public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    byte [] dataToCompress = "This is the test data.".getBytes (StandardCharsets.ISO_8859_1);
		
    try  {
		
        ByteArrayOutputStream byteStream = new ByteArrayOutputStream (dataToCompress.length);
			
        try  {
			
            DeflaterOutputStream deflateStream = new DeflaterOutputStream (byteStream);
				
            try  {
				
                deflateStream.write (dataToCompress);
					
            
				} finally  {
				
                deflateStream.close ();
					
            
				}
        
			} finally  {
			
            byteStream.close ();
				
        
			}
        byte [] compressedData = byteStream.toByteArray ();
			
        FileOutputStream fileStream = new FileOutputStream ("C:/Users/UserName/Desktop/zip_file.zip");
			
        try  {
			
            fileStream.write (compressedData);
				
        
			} finally  {
			
            try  {
				
                fileStream.close ();
					
            
				} catch (Exception e)  {
				
            
				}
        
			}
    
		} catch (Exception e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}