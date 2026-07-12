public class GPTCloneBench  {

public static void main(String[] args) throws IOException  {
	
    String content = Files.readString(Paths.get("D:\\Test.txt"));
		
    int xSum = Arrays.stream(content.split("\\n"))
            .filter(line -> line.contains("x="))
            .mapToInt(line -> Integer.parseInt(line.split("=")[1].trim()))
            .sum();
		
    int ySum = Arrays.stream(content.split("\\n"))
            .filter(line -> line.contains("y="))
            .mapToInt(line -> Integer.parseInt(line.split("=")[1].trim()))
            .sum();
		
    System.out.println ("Sum x is: " + xSum + " Sum y is: " + ySum);
		

	}


}