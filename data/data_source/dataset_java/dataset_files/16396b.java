public class GPTCloneBench  {

public static void main(String args[])  {
	
    int array[] =  {
		33, 55, 13, 46, 87, 42, 10, 34
		};
    Arrays.sort(array);
		
    for (int i = array.length - 1;
		 i >= array.length - 5;
		 --i)  {
		
        System.out.println("Largest 5: " + array[i]);
			
    
		}
    System.out.println("Largest is: " + array[array.length - 1]);
		

	}


}