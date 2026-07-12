public class GPTCloneBench  {

public static void main (String [] args) throws IOException  {
	
    ZipOutputStream zos = new ZipOutputStream (new FileOutputStream (new File ("large.jar")));
		
    zos.putNextEntry (new ZipEntry ("assets.txt"));
		
    zos.write ("not much in here".getBytes ());
		
    zos.closeEntry ();
		
    zos.putNextEntry (new ZipEntry ("hugeFile.out"));
		
    for (int i = 0;
		
    i < 100000000;
		 i ++)  {
		
        zos.write ((int) (Math.round (Math.random () * 100) + 20));
			
    
		}
    zos.closeEntry ();
		
    zos.close ();
		

	}


}