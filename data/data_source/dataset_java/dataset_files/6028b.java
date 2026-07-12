public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner sc = new Scanner (System.in);
		
    String [] [] array = new String [7] [];
		
    array [0] = new String []  {
		"continents", "Asia", "Europe", "Africa", "Australia", "South America", "North America"
		};
    array [1] = new String []  {
		"profession", "teacher", "doctor", "lawyer"
		};
    array [2] = new String []  {
		"brand", "apple", "samsung"
		};
    array [3] = new String []  {
		"name", "lisa", "peter", "sam", "jack"
		};
    array [4] = new String []  {
		"profession", "engineer", "Professor", "Dentist", "Driver"
		};
    array [5] = new String []  {
		"sex", "value", "male", "female"
		};
    array [6] = new String []  {
		"exp", "value", "1", "2", "3", "4"
		};
    int index = sc.nextInt ();
		
    int numRows = array.length;
		 
    String[][] tempReference = new String[numRows][];
		 
    for (int i = 0;
		 i < numRows;
		 i++)  {
		 
        if (i >= index - 1 && i < numRows - 1)  {
			
            tempReference[i] = array[i+1];
				
            array[i] = array[i+1];
				
         
			} else  {
			
            tempReference[i] = array[index - 1];
				 
            array[i] = array[index - 1];
				
         
			}      
    
		}
    array[numRows - 1] = tempReference[numRows - 1];
		 
    for (String[] tempArray : array)  {
		
        for (String s : tempArray)  {
			
            System.out.print(s + " ");
				
        
			}
        System.out.println();
			
    
		}

	}


}