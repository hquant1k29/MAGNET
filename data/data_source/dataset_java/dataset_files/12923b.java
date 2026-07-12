public class GPTCloneBench  {

public static void main(String[] args) throws Exception  {
	
    ArrayList<char[]> myArray = new ArrayList<>();
		
    myArray.add("item1".toCharArray());
		
    myArray.add("item2".toCharArray());
		
    myArray.add("item3".toCharArray());
		
    char[][] charArray2D = myArray.toArray(new char[0][0]);
		
    System.out.println(charArray2D.length);
		
    String str = myArray.stream().map(String::new).collect(Collectors.joining());
		
    char[] charArray1D = str.toCharArray();
		
    System.out.println(charArray1D.length);
		

	}


}