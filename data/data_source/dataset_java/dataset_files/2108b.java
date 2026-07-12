public class GPTCloneBench  {

 public static void main (String [] args) throws IOException  {
	
    File f = new File("D:\\Test.txt");
		
    BufferedReader br = new BufferedReader (new FileReader(f));
		
    String st;
		
    int xSum = 0;
		
    int ySum = 0;
		
    while ((st = br.readLine()) != null) {
		
        if (st.startsWith("x=")) {
			
            xSum += Integer.parseInt(st.split("=")[1].trim());
				
        
			}
        if (st.startsWith("y=")) {
			
            ySum += Integer.parseInt(st.split("=")[1].trim());
				
        
			}
    
		}
    System.out.println("Sum x is: " + xSum + " Sum y is: " + ySum);
		

	}


}