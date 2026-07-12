public class GPTCloneBench  {

 public static void main (String args []) throws IOException  {
	
	 BufferedReader input = new BufferedReader (new InputStreamReader (System.in));
		
	 int sumOfGrades = 0;
		
	 double avgGrade = 0;
		
	 
	 System.out.print ("Number of grades?");
		
	 int num = Integer.parseInt (input.readLine ());
		
	 double [] marks = new double [num];
		
	 int count = 0;
		
	 while (num > 0)
	  {
		
	 System.out.print ("Enter grade # " + (count + 1) + ": ");
			
	 marks [count] = Double.parseDouble (input.readLine ());
			
	 sumOfGrades += marks[count];
			
	 num--;
			
	 count++;
			
	 
		}
	 avgGrade = (double) sumOfGrades / count;
		
	 System.out.println ("Your grades average is " + avgGrade);
		

	}


}