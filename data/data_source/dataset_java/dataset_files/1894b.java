public class GPTCloneBench  {

public static void myMethod(String...args) throws Exception  {
	
    ArrayList<char[]> myList = new ArrayList<char[]>();
		
    myList.add("string1".toCharArray());
		
    myList.add("string2".toCharArray());
		
    myList.add("string3".toCharArray());
		
    char[][] charArray2D = myList.toArray(new char[myList.size()][]);
		
    System.out.println(charArray2D.length);
		
    StringBuilder sb = new StringBuilder();
		
    for (char[] c : myList) {
		
        sb.append(String.copyValueOf(c));
			
    
		}
    char[] finalArray = sb.toString().toCharArray();
		
    System.out.println(finalArray.length);
		

	}


}