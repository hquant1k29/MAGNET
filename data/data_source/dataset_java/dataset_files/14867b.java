 public class Main  {

    public static void main(String[] args)  {
	
        Scanner scanner = new Scanner(System.in);
		
        try  {
		
            Double result = stream(scanner.nextLine().split("\\s"))
                                        .map(Double::parseDouble)
                                        .findFirst()
                                        .orElseThrow(NumberFormatException::new);
			
            System.out.println("result = " + result);
			
        
		} catch (NumberFormatException e)  {
		
            System.out.println("Not a Number");
			
        
		}
    
	}

}
