public class GPTCloneBench  {

public static void main (String [] args) {
	 
    char cont = 'E';
		 
    do  {
		 
        int temp1 = fetchTemperature();
			 
        String scale1 = fetchScaleType();
			 
        String scale2 = determineScale();
			 
        System.out.print ("Your final temp is: " + convertTemperatures(temp1, scale1, scale2) + ' ' + scale2);
			 
    
		} while (cont == 'N');
		

	}


}