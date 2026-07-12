public class GPTCloneBench  {

 public static void main (String[] args) throws IOException  {
	
	 BufferedReader input = new BufferedReader (new InputStreamReader (System.in));
		
	 int totalGrades = 0;
		
	 double gradeAverage = 0;
		
	 System.out.print ("How many grades will you enter?");
		
	 int num = Integer.parseInt (input.readLine ());
		
	 double [] gradesArr = new double [num];
		
	 int x = 0;
		
	 while (num > 0)
	  {
		
	 System.out.print ("Enter grade # " + (x + 1) + ": ");
			
	 gradesArr [x] = Double.parseDouble (input.readLine ());
			
	 totalGrades += gradesArr [x];
			
	 num--;
			
	 x++;
			
	 
		}
	 gradeAverage = (double) totalGrades / x;
		
	 System.out.println ("Your grades average is " + gradeAverage);
		

	}


}