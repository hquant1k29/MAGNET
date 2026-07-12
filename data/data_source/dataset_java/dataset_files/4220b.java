public class GPTCloneBench  {

 public static void main(String[] args) throws IOException  {
	
    File dir = new File("documents");
		
    String source = dir.getCanonicalPath() + File.separator + "data.txt";
		
    String dest = dir.getCanonicalPath() + File.separator + "backup.txt";
		
    FileInputStream fis = new FileInputStream(new File(source));
		
    BufferedReader in = new BufferedReader(new InputStreamReader(fis));
		
    FileWriter fstream = new FileWriter(dest, true);
		
    BufferedWriter out = new BufferedWriter(fstream);
		
    String aLine = null;
		
    while ((aLine = in.readLine()) != null)  {
		
        out.write(aLine);
			
        out.newLine();
			
    
		}
    in.close();
		
    out.close();
		 

	}


}