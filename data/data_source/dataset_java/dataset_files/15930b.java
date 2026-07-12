public class GPTCloneBench  {

 public static void main(String [] args) {
	
    String x = "gdfg";
		
    int xLeng = x.length();
		
    System.out.println("x length: " + xLeng);
		
    System.out.println();
		
    String[] LineArr = Split(x, 30, 210);
		
    for(int i=0;
		 i<LineArr.length;
		 i++) {
		
        int lineLeng = LineArr[i].length();
			
        System.out.println("lines[" + i + "]: (len: " + lineLeng + ") : " + LineArr[i]);
			
    
		}

	}


}