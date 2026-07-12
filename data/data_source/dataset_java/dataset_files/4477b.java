public class GPTCloneBench  {

 public static void main (String args []) throws IOException  {
	
	 BufferedReader datain = new BufferedReader (new InputStreamReader (System.in));
		
	 int totalGrades = 0;
		
	 double gradeAverage = 0;
		
	 System.out.print ("How many grades will you enter?");
		
	 int num = Integer.parseInt (datain.readLine ());
		
	 double [] scores = new double [num];
		
	 int count = 0;
		
	 while (num > 0)  {
		
	 System.out.print ("Please enter grade # " + (count + 1) + ": ");
			
	 scores [count] = Double.parseDouble (datain.readLine ());
			
	 totalGrades += scores[count];
			
	 num--;
			
	 count++;
			
	 
		}
	 gradeAverage = (double) totalGrades / count;
		
	 System.out.println ("Your grades average is " + gradeAverage);
		

	}


}