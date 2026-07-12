public class GPTCloneBench  {

 public static void main (String [] args) throws IOException {
	
    File myFile = new File("D:\\Test.txt");
		
    BufferedReader reader = new BufferedReader(new FileReader(myFile));
		
    String text;
		
    int xSum = 0;
		
    int ySum = 0;
		
    while((text = reader.readLine()) != null) {
		
        if(text.startsWith("x=")) {
			
            xSum += Integer.parseInt(text.split("=")[1].trim());
				
        
			}
        if(text.startsWith("y=")) {
			
            ySum += Integer.parseInt(text.split("=")[1].trim());
				
        
			}
    
		}
    System.out.println("Sum x is: " + xSum + " Sum y is: " + ySum);
		

	}


}