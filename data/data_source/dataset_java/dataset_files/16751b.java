public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner scn = new Scanner (System.in);
		
    List<Integer> numbers = new ArrayList<>();
		
    for(int i=1;
		 i<=5;
		 i++)  {
		
        System.out.println("Enter number " + i);
			
        numbers.add(scn.nextInt());
			
    
		}
    numbers.sort(Comparator.comparingInt(Math::abs));
		
    System.out.println("The number near to zero is " + numbers.get(0));
		

	}


}