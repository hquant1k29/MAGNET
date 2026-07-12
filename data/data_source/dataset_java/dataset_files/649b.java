public class GPTCloneBench  {

 public static void main (String [] args) throws IOException {
	
    File f = new File("D:\\Test.txt");
		
    BufferedReader br = new BufferedReader (new FileReader(f));
		
    String l;
		
    int xSum = 0;
		
    int ySum = 0;
		
    while ((l = br.readLine()) != null) {
		
        if (l.startsWith("x=")) {
			
            xSum += Integer.parseInt(l.split("=")[1].trim());
				
        
			}
        if (l.startsWith("y=")) {
			
            ySum += Integer.parseInt(l.split("=")[1].trim());
				
        
			}
    
		}
    System.out.println("Sum x is: " + xSum + " Sum y is: " + ySum);
		

	}


}