public class GPTCloneBench  {

public static void main(String[] args) throws IOException  {
	
    try(ZipOutputStream zos = new ZipOutputStream(new FileOutputStream("big.jar"))) {
		
        zos.putNextEntry(new ZipEntry("resource.txt"));
			
        zos.write("a little bit here".getBytes());
			
        zos.closeEntry();
			
        zos.putNextEntry(new ZipEntry("megaFile.out"));
			
        IntStream.range(0, 10000000).forEach(i ->  {
			
            try  {
				
                zos.write((int) (Math.random() * 100) + 20);
					
            
				} catch (IOException e)  {
				
                e.printStackTrace();
					
            
				}
        
			});
			
        zos.closeEntry();
			
    
		}

	}


}