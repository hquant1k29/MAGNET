public class GPTCloneBench  {

  public static void main (String args [])  {
	
    HashMap < String, Integer > mp = new HashMap < String, Integer > ();
		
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
					
                if (mp.size () > 0 && mp.containsKey (nextElement))  {
					
                    int val = 0;
						
                    if (mp.get (nextElement) != null)  {
						
                        val = (Integer) mp.get (nextElement);
							
                        val = val + 1;
							
                    
						}
                    mp.put (nextElement, val);
						
                
					} else  {
					
                    mp.put (nextElement, 1);
						
                
					}
            
				}
        
			}
        for (Map.Entry < String, Integer > entry : mp.entrySet ())  {
			
            System.out.println (entry.getKey () + " : " + entry.getValue ());
				
        
			}
    
		} catch (FileNotFoundException e)  {
		
        e.printStackTrace ();
			
    
		} catch (IOException e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}