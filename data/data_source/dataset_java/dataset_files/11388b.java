public class GPTCloneBench  {

 public static void main(String [] args) {
	
    String x = "gdfg";
		
    int xLen = x.length();
		
    System.out.println("x length: " + xLen);
		
    System.out.println();
		
    String [] letters = Split(x, 30, 210);
		
    for(int i=0;
		 i<letters.length;
		 i++) {
		
        int lineLen = letters[i].length();
			
        System.out.println("lines[" + i + "]: (len: " + lineLen + ") : " + letters[i]);
			
    
		}

	}


}