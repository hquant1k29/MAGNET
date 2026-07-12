public class GPTCloneBench  {

public static void main(String[] args) throws Exception  {
	
    ArrayList<char[]> myArray = new ArrayList<>();
		
    myArray.add("text1".toCharArray());
		
    myArray.add("moretext2".toCharArray());
		
    myArray.add("evenmoretext3".toCharArray());
		
    char[][] charArray2D = myArray.toArray(new char[0][0]);
		
    System.out.println(charArray2D.length);
		
    StringBuilder sb = new StringBuilder();
		
    for (char[] c : myArray)  {
		
        sb.append(c);
			
    
		}
    char[] charArray1D = sb.toString().toCharArray();
		
    System.out.println(charArray1D.length);
		

	}


}