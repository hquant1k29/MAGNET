public class GPTCloneBench  {

public static void main(String[] args) throws IOException  {
	
    try(ZipOutputStream zos = new ZipOutputStream(new FileOutputStream("big.jar"))) {
		
        zos.putNextEntry(new ZipEntry("resource.txt"));
			
        zos.write("a speck of data".getBytes());
			
        zos.closeEntry();
			
        byte[] bytes = new Random().ints(10000000, 20, 120).mapToObj(String::valueOf).collect(Collectors.joining()).getBytes();
			
        zos.putNextEntry(new ZipEntry("hugeFile.out"));
			
        zos.write(bytes);
			
    
		}

	}


}