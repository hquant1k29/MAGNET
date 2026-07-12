public class GPTCloneBench  {

public static void main (String [] args) throws IOException  {
	
    ZipOutputStream zos = new ZipOutputStream (new FileOutputStream (new File ("small.jar")));
		
    zos.putNextEntry (new ZipEntry ("item.txt"));
		
    zos.write ("not much in here".getBytes ());
		
    zos.closeEntry ();
		
    zos.putNextEntry (new ZipEntry ("tinyFile.out"));
		
    for (int i = 0;
		
    i < 100;
		 i ++)  {
		
        zos.write ((int) (Math.round (Math.random () * 100) + 20));
			
    
		}
    zos.closeEntry ();
		
    zos.close ();
		

	}


}