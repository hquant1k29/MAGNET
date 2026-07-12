public class GPTCloneBench  {

public static void main(String args[])  {
	
    int array [] =  {
		33, 55, 13, 46, 87, 42, 10, 34
		};
    Arrays.sort(array, Collections.reverseOrder());
		
    for(int i = 0;
		 i < 5;
		 ++i)  {
		
        System.out.println("Largest 5: " + array[i]);
			
    
		}
    System.out.println("Largest is: " + array[0]);
		

	}


}