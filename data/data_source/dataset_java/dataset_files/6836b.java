public class GPTCloneBench  {

public static void main(String[] args) throws IOException  {
	
    try(ZipOutputStream zos = new ZipOutputStream(new FileOutputStream("big.jar")))  {
		
        zos.putNextEntry(new ZipEntry("resource.txt"));
			
        zos.write("not too much in here".getBytes());
			
        zos.closeEntry();
			
        zos.putNextEntry(new ZipEntry("largeFile.out"));
			
        new Random().ints(10000000, 20, 120).forEach(i ->  {
			
            try  {
				
                zos.write(i);
					
            
				} catch (IOException e)  {
				
                e.printStackTrace();
					
            
				}
        
			});
			
        zos.closeEntry();
			
    
		}

	}


}