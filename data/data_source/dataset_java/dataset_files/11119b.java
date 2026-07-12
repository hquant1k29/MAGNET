public class GPTCloneBench  {

public static void main (String [] args)  {
	
	int [] large = new int[10];
		
	int [] array =  {
		33, 55, 13, 46, 87, 42, 10, 34, 43, 56
		};
	for (int i = 0;
		 i < array.length ;
		 i++)  {
		
		large [i] = getMax(array) ;
			
	
		}
	System.out.println(Arrays.toString (Arrays.copyOf (large, 5)));
		

	}


}