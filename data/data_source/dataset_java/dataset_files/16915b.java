public class GPTCloneBench  {

public static void main (String[] args) throws IOException  {
	
    BufferedReader reader = Files.newBufferedReader(Paths.get("D:\\Test.txt"));
		
    List<String> lines = CharStreams.readLines(reader);
		
    int xSum = 0, ySum = 0;
		
    for (String line : lines)  {
		
        if (line.contains("x=")) 
            xSum += Integer.parseInt(line.split("=")[1].trim());
			
        if (line.contains("y=")) 
            ySum += Integer.parseInt(line.split("=")[1].trim());
			
    
		}
    System.out.println ("Sum x is: " + xSum + " Sum y is: " + ySum);
		

	}


}