public class GPTCloneBench  {

public static void main (String [] args) throws IOException  {
	
    try (ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(new File("big.jar"))))  {
		
        zos.putNextEntry(new ZipEntry("resource.txt"));
			
        zos.write("not too much in here".getBytes());
			
        zos.closeEntry();
			
        zos.putNextEntry(new ZipEntry("largeFile.out"));
			
        IntStream.range(0, 10000000)
            .forEach(i ->  {
			
                try  {
				
                    zos.write((int) (Math.round(Math.random() * 100) + 20));
					
                
				} catch (IOException e)  {
				
                    e.printStackTrace();
					
                
				}
            
			});
			
        zos.closeEntry();
			
    
		}

	}


}