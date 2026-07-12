public class GPTCloneBench  {

public static void myMethod(String input) throws Exception  {
	
    ArrayList<char[]> myList = new ArrayList<char[]>();
		
    myList.add(input.toCharArray());
		
    myList.add(input.toCharArray());
		
    myList.add(input.toCharArray());
		
    char[][] charArray2D = myList.toArray(new char[myList.size()][]);
		
    System.out.println(charArray2D.length);
		
    StringBuilder stringBuilder = new StringBuilder();
		
    for (char[] c : myList) {
		
        stringBuilder.append(String.copyValueOf(c));
			
    
		}
    char[] finalArray = stringBuilder.toString().toCharArray();
		
    System.out.println(finalArray.length);
		

	}


}