public class GPTCloneBench  {

 public static int countLines (File input) throws IOException  {
	
        int count = 0;
		
        DataInputStream dis = new DataInputStream(new FileInputStream(input));
		
        while(dis.available()>0 ) {
		
            if(dis.read() == '\n') {
			
                count++;
				
            
			}
        
		}
        dis.close();
		
        return count;
		

	}


}