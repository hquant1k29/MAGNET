public class GPTCloneBench  {

  public void unzip ()  {
	try  {
		
        File zipFileStream = new FileInputStream (_zipFile);
			
        ZipInputStream zipStream = new ZipInputStream (zipFileStream);
			
        ZipEntry zipEntry = null;
			
        while ((zipEntry = zipStream.getNextEntry ()) != null)  {
			
            Log.v ("Decompress", "Unzipping " + zipEntry.getName ());
				
            if (zipEntry.isDirectory ())  {
				
                _dirChecker (zipEntry.getName ());
					
            
				} else  {
				
                FileOutputStream outputFileStream = new FileOutputStream (_location + zipEntry.getName ());
					
                BufferedOutputStream buffOutStream = new BufferedOutputStream (outputFileStream);
					
                byte [] buffer = new byte [1024];
					
                int bytesRead;
					
                while((bytesRead = zipStream.read (buffer)) != -1) {
					
                    buffOutStream.write(buffer, 0, bytesRead);
						
                
					}
                buffOutStream.flush();
					
                buffOutStream.close();
					
                zipStream.closeEntry();
					
                outputFileStream.close();
					
            
				}
        
			}
        zipStream.close();
			
        Log.d ("Unzip", "Unzipping complete. path :  " + _location);
			
    
		} catch(Exception e)  {
		
        Log.e ("Decompress", "unzip", e);
			
        Log.d ("Unzip", "Unzipping failed");
			
    
		}

	}


}