public class GPTCloneBench  {

 public static void main(String [] args) {
	
    String x = "gdfg";
		
    int xLength = x.length();
		
    System.out.println("x length: " + xLength);
		
    System.out.println();
		
    String[] xLines = Split(x, 30, 210);
		
    for(int i=0;
		 i<xLines.length;
		 i++) {
		
        int lineLength = xLines[i].length();
			
        System.out.println("lines[" + i + "]: (len: " + lineLength + ") : " + xLines[i]);
			
    
		}

	}


}