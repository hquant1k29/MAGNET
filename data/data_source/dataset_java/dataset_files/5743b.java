public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int numberofDays;
		
    int sharePoints;
		
    Scanner keyboard = new Scanner (System.in);
		
    userInputReader (numberofDays, sharePoints, keyboard);
		
    numberofDays = validator (numberofDays, keyboard);
		
    outPutTablePrinter (numberofDays, sharePoints);
		

	}


}