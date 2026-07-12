public class GPTCloneBench  {

 public static void main (String [] args) throws FileNotFoundException, IOException  {
	
    Scanner fin = new Scanner(new FileInputStream("line.srt"));
		
    FileWriter fw = new FileWriter("newline.srt");
		
    BufferedWriter bw = new BufferedWriter(fw);
		
    
    while (fin.hasNextLine())  {
		
        String line = fin.nextLine();
			
        if (!line.trim().equals(""))  {
			
            bw.write(line);
				
            bw.newLine();
				
        
			}
    
		}
    fin.close();
		
    bw.close();
		

	}


}