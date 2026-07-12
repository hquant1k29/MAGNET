public class GPTCloneBench  {

 public int read() throws IOException  {
	 
   if ((currentFilePos > 0) || (currentBufferPos > 0) || (currentLineReadPos > 0))  {
		 
      if (!lineBuffered) 
         fillLineBuffer();
			 
      if (lineBuffered)  {
			 
         if (currentLineReadPos == 0) 
            lineBuffered = false;
				 
         return currentLine[currentLineReadPos--];
				 
      
			} 
   
		} else  {
		 
      return -1;
			 
   
		} 
   return 0;
		 

	} 


}