public class GPTCloneBench  {

public static void main(String[] args) throws Exception  {
	
    List<char[]> myArray = new ArrayList<>();
		
    myArray.add("box1".toCharArray());
		
    myArray.add("box2".toCharArray());
		
    myArray.add("box3".toCharArray());
		
    char[][] charArray2D = myArray.toArray(new char[0][0]);
		
    System.out.println(charArray2D.length);
		
    StringJoiner sj = new StringJoiner("");
		
    for (char[] c : myArray)  {
		
        sj.add(String.valueOf(c));
			
    
		}
    char[] charArray1D = sj.toString().toCharArray();
		
    System.out.println(charArray1D.length);
		

	}


}