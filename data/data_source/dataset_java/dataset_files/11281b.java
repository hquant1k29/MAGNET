public class GPTCloneBench  {

public static void main (String[] args) throws IOException  {
	
    try (BufferedReader br = new BufferedReader(new FileReader("D:\\Test.txt")))  {
		
        Pattern pattern = Pattern.compile("(x|y)=\\s*(\\d+)");
			
        Matcher matcher;
			
        int xSum = 0, ySum = 0;
			
        String line;
			
        while ((line = br.readLine()) != null)  {
			
            matcher = pattern.matcher(line);
				
            while (matcher.find())  {
				
                if (matcher.group(1).equals("x")) 
                    xSum += Integer.parseInt(matcher.group(2));
					
                else if(matcher.group(1).equals("y")) 
                    ySum += Integer.parseInt(matcher.group(2));
					
            
				}
        
			}
        System.out.println ("Sum x is: " + xSum + " Sum y is: " + ySum);
			
    
		}

	}


}