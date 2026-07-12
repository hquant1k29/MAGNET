public class GPTCloneBench  {

  public void unzip ()  {
	 try  {
		
        File zipFile = new FileInputStream (_zipFile);
			
        ZipInputStream zipInputStream = new ZipInputStream (zipFile);
			
        ZipEntry zipEntry = null;
			
        while ((zipEntry = zipInputStream.getNextEntry ()) != null)  {
			
            Log.v ("Decompress", "Unzipping " + zipEntry.getName ());
				
            if (zipEntry.isDirectory ())  {
				
                _dirChecker (zipEntry.getName ());
					
            
				} else  {
				
                FileOutputStream outFileStream = new FileOutputStream (_location + zipEntry.getName ());
					
                BufferedOutputStream bufferOut = new BufferedOutputStream (outFileStream);
					
                byte [] buffer = new byte [1024];
					
                int bytes;
					
                while((bytes = zipInputStream.read (buffer)) != -1) {
					
                    bufferOut.write(buffer, 0, bytes);
						
                
					}
                bufferOut.flush();
					
                bufferOut.close();
					
                zipInputStream.closeEntry();
					
                outFileStream.close();
					
            
				}
        
			}
        zipInputStream.close();
			
        Log.d ("Unzip", "Unzipping complete. path :  " + _location);
			
    
		} catch (Exception e)  {
		
        Log.e ("Decompress", "unzip", e);
			
        Log.d ("Unzip", "Unzipping failed");
			
    
		}

	}


}