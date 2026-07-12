public class GPTCloneBench  {

 public static void main (String [] args) {
	 
    String x = "gdfg";
		 
    int lengthX = x.length();
		 
    System.out.println("x length: " +lengthX);
		 
    String [] output = Split(x, 30, 210);
		 
    System.out.println();
		 
    for (int i = 0;
		 i < output.length;
		 i++)  {
		 
        int lenX = output[i].length();
			 
        System.out.println("lines[" + i +"]: (len: " + lenX +") :" + output[i]);
			 
    
		} 

	} 


}