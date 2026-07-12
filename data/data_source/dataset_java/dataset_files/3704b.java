public class GPTCloneBench  {

 public static void main (String args []) throws IOException
	  {
	
	 BufferedReader input = new BufferedReader (new InputStreamReader (System.in));
		
	 int totalGrades = 0;
		
	 double gradeAverage = 0;
		
	 System.out.print ("Number of grades?");
		
	 int num = Integer.parseInt (input.readLine ());
		
	 double [] gradeArray = new double [num];
		
	 int count = 0;
		
	 while (num > 0)
	  {
		
	 System.out.print ("Enter grade # " + (count + 1) + ": ");
			
	 gradeArray [count] = Double.parseDouble (input.readLine ());
			
	 totalGrades += gradeArray [count];
			
	 num --;
			
	 count ++;
			
	 
		}
	 gradeAverage = (double) totalGrades / count;
		
	 System.out.println ("Your grades average is " + gradeAverage);
		

	}


}