public class GPTCloneBench  {

public static void main(String[] args)throws IOException  {
	
    File file1 = new File("Code.txt");
		
    File file2 = new File("Dest.txt");
		
    FileReader fr = new FileReader(file1);
		
    BufferedReader br = new BufferedReader(fr);
		
    FileWriter fw = new FileWriter(file2, true);
		
    PrintWriter pw = new PrintWriter(fw);
		
    String line;
		
    while((line = br.readLine()) != null) {
		
        pw.println(line);
			
    
		}
    pw.close();
		
    br.close();
		

	}


}