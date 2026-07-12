public class GPTCloneBench  {

 public static void main(String[] args) throws IOException  {
	
	  BufferedReader dataIn = new BufferedReader (new InputStreamReader (System.in));
		
	  int totalGrades = 0;
		
	  double gradeAverage = 0;
		
	  System.out.print("How many grades will you enter?");
		
	  int numGrades = Integer.parseInt (dataIn.readLine ());
		
	  double[] scores = new double[numGrades];
		
	  int count = 0;
		
	  while (numGrades > 0)  {
		
	   System.out.print(" Enter grade #" + (count + 1) + ": ");
			
	   scores[count] = Double.parseDouble (dataIn.readLine ());
			
	   totalGrades += scores[count];
			
	   numGrades--;
			
	   count++;
			
	  
		}
	  gradeAverage = (double) totalGrades / count;
		
	  System.out.println("Your grades average is " + gradeAverage);
		

	}


}