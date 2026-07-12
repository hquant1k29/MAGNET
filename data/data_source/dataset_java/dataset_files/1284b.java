public class GPTCloneBench  {

   public static void main (String args [])  {
	
    ConcurrentSkipListMap< String, Integer > cslm = new ConcurrentSkipListMap< String, Integer > ();
		
    try  {
		
        FileInputStream fis = new FileInputStream ("Test.txt");
			
        DataInputStream in = new DataInputStream (fis);
			
        BufferedReader br = new BufferedReader (new InputStreamReader (in));
			
        String line;
			
        int countValue = 1;
			
        while ((line = br.readLine ()) != null)  {
			
            line = line.replaceAll ("[-+.^:;
				,()\"\\[\\]]", "");
				
            StringTokenizer st = new StringTokenizer (line, " ");
				
            while (st.hasMoreTokens ())  {
				
                String nextElement = (String) st.nextElement ();
					
                if (cslm.size () > 0 && cslm.containsKey (nextElement))  {
					
                    int val = 0;
						
                    if (cslm.get (nextElement) != null)  {
						
                        val = (Integer) cslm.get (nextElement);
							
                        val = val + 1;
							
                    
						}
                    cslm.put (nextElement, val);
						
                
					} else  {
					
                    cslm.put (nextElement, 1);
						
                
					}
            
				}
        
			}
        for (Map.Entry < String, Integer > entry : cslm.entrySet ())  {
			
            System.out.println (entry.getKey () + " : " + entry.getValue ());
				
        
			}
    
		} catch (FileNotFoundException e)  {
		
        e.printStackTrace ();
			
    
		} catch (IOException e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}