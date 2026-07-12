public class GPTCloneBench  {

 public int[] solution (String S, int[] P, int[] Q)  {
	
   int[] result = new int[P.length];
		
   String[] characterInput = S.split("");
		
   int[] integerInput = new int[characterInput.length];
		   for(int counter = 0;
		 counter < characterInput.length;
		 counter++)  {
		
       switch(characterInput[counter])  {
			
           case "A":
               integerInput[counter] = 1;
				
               break;
				
           case "C":
               integerInput[counter] = 2;
				
               break;
				
           case "G":
               integerInput[counter] = 3;
				
               break;
				
           case "T":
               integerInput[counter] = 4;
				
               break;
				
       
			}
   
		}   for (int index = 0;
		 index < P.length;
		 index++)  {
		
       int[] subArray = Arrays.copyOfRange(integerInput, P[index], Q[index] + 1);
			
       int minimumValue = minimum (subArray);
			
       result[index] = minimumValue;
			
   
		}   return result;
		

	}


}