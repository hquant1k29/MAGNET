public class GPTCloneBench  {

public static void main (String [] args) throws IOException  {
	
    int[] sums = Files.lines(Paths.get("D:\\Test.txt"))
        .filter(str -> str.contains("x=") || str.contains("y="))
        .mapToInt(str -> Integer.parseInt(str.split("=")[1].trim()))
        .sum();
		
    System.out.println ("Sum x is: " + sums[0] + " Sum y is: " + sums[1]);
		

	}


}