public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Scanner sc = new Scanner (System.in);
		
    //intialize array
    String [] [] arr = new String [7] [];
		
    arr [0] = new String []  {
		"continents","Asia","Europe","Africa","Australia","South America","North America"
		};
    arr [1] = new String []  {
		"profession","teacher","doctor","lawyer"
		};
    arr [2] = new String []  {
		"brand","apple","samsung"
		};
    arr [3] = new String []  {
		"name","lisa","peter","sam","jack"
		};
    arr [4] = new String []  {
		"profession","engineer","Professor","Dentist","Driver"
		};
    arr [5] = new String []  {
		"sex","value","male","female"
		};
    arr [6] = new String []  {
		"exp","value","1","2","3","4"
		};
    //receieve the index from the user 
    int position = sc.nextInt ();
		
    //create the pointer for the index
    String [] tempReference = arr [position - 1];
		
    //shift the index from the received index
    for (int k=position - 1 ;
		 k < arr.length - 1 ;
		 k++)  {
		
        arr [k] = arr [k + 1];
			
    
		}
    //fill the reference index of array details
    arr [arr.length - 1] = tempReference;
		
    //for loop to traverse through the array
    for (String [] tempArray : arr)  {
		
        for (String s : tempArray)  {
			
            System.out.print (s + " ");
				
        
			}
        System.out.println ();
			
    
		}

	}


}