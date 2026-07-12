public class GPTCloneBench  {

public static void main(String[] args) throws Exception  {
	
    ArrayList<char[]> myArray = new ArrayList<>();
		
    myArray.add("foo1".toCharArray());
		
    myArray.add("foo2".toCharArray());
		
    myArray.add("foo3".toCharArray());
		
    char[][] charArray2D = myArray.toArray(new char[myArray.size()][]);
		
    System.out.println(charArray2D.length);
		
    StringBuilder sb = new StringBuilder();
		
    myArray.forEach(c -> sb.append(new String(c)));
		
    char[] charArray1D = sb.toString().toCharArray();
		
    System.out.println(charArray1D.length);
		

	}


}