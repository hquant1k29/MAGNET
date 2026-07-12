public class GPTCloneBench  {

public static void main(String[] args) throws Exception  {
	
    List<char[]> myArray = new ArrayList<>();
		
    myArray.add("bar1".toCharArray());
		
    myArray.add("bar2".toCharArray());
		
    myArray.add("bar3".toCharArray());
		
    char[][] charArray2D = myArray.toArray(new char[0][0]);
		
    System.out.println(charArray2D.length);
		
    StringBuilder sb = myArray.stream().map(String::new).collect(StringBuilder::new, StringBuilder::append, StringBuilder::append);
		
    char[] charArray1D = sb.toString().toCharArray();
		
    System.out.println(charArray1D.length);
		

	}


}