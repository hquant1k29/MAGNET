 public class Main  {

    public static void main(String[] args)  {
	
        Scanner scanner = new Scanner(System.in);
		
        try  {
		
            Double result = Optional.of(scanner.nextLine())
                                    .map(Double::parseDouble)
                                    .orElseThrow(() -> new NumberFormatException("Not a Number"));
			
            System.out.println("result = " + result);
			
        
		} catch (NumberFormatException e)  {
		
            System.out.println(e.getMessage());
			
        
		}
    
	}

}
