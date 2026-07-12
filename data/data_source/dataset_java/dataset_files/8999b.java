public class GPTCloneBench  {

  public static void main (String [] args) throws IOException  {
	
	 BufferedReader dataIn = new BufferedReader (new InputStreamReader (System.in));
		
	 int totalGrades = 0;
		
	 double gradeAverage = 0;
		
	 System.out.print ("Number of grades?");
		
	 int numGrades = Integer.parseInt (dataIn.readLine ());
		
	 double [] grades = new double [numGrades];
		
	 int count = 0;
		
	 while (numGrades > 0)  {
		
	 System.out.print ("Enter grade # " + (count + 1) + ": ");
			
	 grades [count] = Double.parseDouble (dataIn.readLine ());
			
	 totalGrades += grades [count];
			
	 numGrades --;
			
	 count ++;
			
	 
		}
	 gradeAverage = (double) totalGrades / count;
		
	 System.out.println ("Your grades average is " + gradeAverage);
		

	}


}