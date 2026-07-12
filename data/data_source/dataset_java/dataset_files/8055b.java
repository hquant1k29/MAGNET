public class GPTCloneBench  {

public static void main(String[] args) throws Exception  {
	
    List<char[]> myArray = new CopyOnWriteArrayList<>();
		
    myArray.add("data1".toCharArray());
		
    myArray.add("data2".toCharArray());
		
    myArray.add("data3".toCharArray());
		
    char[][] charArray2D = myArray.toArray(new char[0][0]);
		
    System.out.println(charArray2D.length);
		
    StringBuilder sb = new StringBuilder();
		
    myArray.forEach(c -> sb.append(c));
		
    char[] charArray1D = sb.toString().toCharArray();
		
    System.out.println(charArray1D.length);
		

	}


}