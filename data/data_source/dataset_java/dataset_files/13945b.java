public class GPTCloneBench  {

public static void main (String[] args) throws IOException  {
	
    Properties properties = new Properties();
		
    properties.load(new FileInputStream("D:\\Test.txt"));
		
    int xSum = properties.entrySet().stream()
                         .filter(e -> e.getKey().toString().startsWith("x"))
                         .mapToInt(e -> Integer.parseInt(e.getValue().toString()))
                         .sum();
		
    int ySum = properties.entrySet().stream()
                         .filter(e -> e.getKey().toString().startsWith("y"))
                         .mapToInt(e -> Integer.parseInt(e.getValue().toString()))
                         .sum();
		
    System.out.println ("Sum x is: " + xSum + " Sum y is: " + ySum);
		

	}


}