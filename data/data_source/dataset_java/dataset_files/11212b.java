public class GPTCloneBench  {

public static void main(String[] args) throws FileNotFoundException  {
	
    Scanner scanner = new Scanner(new File("D:\\Test.txt"));
		
    int xSum = 0, ySum = 0;
		
    while (scanner.hasNextLine())  {
		
        String line = scanner.nextLine();
			
        if (line.contains("x="))
            xSum += Integer.parseInt(line.split("=")[1].trim());
			
        if (line.contains("y="))
            ySum += Integer.parseInt(line.split("=")[1].trim());
			
    
		}
    System.out.println("Sum x is: " + xSum + " Sum y is: " + ySum);
		

	}


}