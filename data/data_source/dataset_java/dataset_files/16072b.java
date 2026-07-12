public class GPTCloneBench  {

public static void main(String[] args) throws Exception  {
	
    List<char[]> myArray = new Vector<>();
		
    myArray.add("example1".toCharArray());
		
    myArray.add("example2".toCharArray());
		
    myArray.add("example3".toCharArray());
		
    char[][] charArray2D = myArray.toArray(new char[0][0]);
		
    System.out.println(charArray2D.length);
		
    String finalStr = myArray.stream().map(String::copyValueOf).collect(Collectors.joining());
		
    char[] charArray1D = finalStr.toCharArray();
		
    System.out.println(charArray1D.length);
		

	}


}