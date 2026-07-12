public class GPTCloneBench  {

public static void main(String[] args) throws Exception  {
	
    ArrayList<char[]> myArray = new ArrayList<>();
		
    myArray.add("element1".toCharArray());
		
    myArray.add("element2".toCharArray());
		
    myArray.add("element3".toCharArray());
		
    char[][] charArray2D = myArray.toArray(new char[0][0]);
		
    System.out.println(charArray2D.length);
		
    StringBuffer sb = new StringBuffer();
		
    for (char[] c : myArray)  {
		
        sb.append(c);
			
    
		}
    char[] charArray1D = sb.toString().toCharArray();
		
    System.out.println(charArray1D.length);
		

	}


}