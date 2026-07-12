public class GPTCloneBench  {

public static void main(String[] args) throws IOException  {
	
    Scanner scanner = new Scanner(new File("." + File.separator + "Code.txt"));
		
    PrintStream out = new PrintStream(new FileOutputStream("." + File.separator + "Dest.txt", true));
		
    while (scanner.hasNextLine())  {
		
        out.println(scanner.nextLine());
			
    
		}
    scanner.close();
		
    out.close();
		

	}


}