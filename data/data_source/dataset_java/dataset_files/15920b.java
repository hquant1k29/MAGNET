public class GPTCloneBench  {

public static void main(String[] args) throws IOException  {
	
    try(ZipOutputStream zos = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream("big.jar")))) {
		
        zos.putNextEntry(new ZipEntry("resource.txt"));
			
        zos.write("not too much in here".getBytes());
			
        zos.putNextEntry(new ZipEntry("largeFile.out"));
			
        ByteBuffer byteBuffer = ByteBuffer.allocate(10000000);
			
        byteBuffer.asIntBuffer().put(new Random().ints(10000000, 20, 120).toArray());
			
        zos.write(byteBuffer.array());
			
        zos.finish();
			
    
		}

	}


}