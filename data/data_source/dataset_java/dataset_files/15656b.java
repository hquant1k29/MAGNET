public class GPTCloneBench  {

public static int countLines(String str)  {
	
    if (str == null || str.isEmpty())
        return 0;
		    Scanner scanner = new Scanner(str);
		
    int linesNum = 0;
		
    while (scanner.hasNextLine())  {
		
        scanner.nextLine();
			
        linesNum++;
			
    
		}
    return linesNum;
		

	}


}