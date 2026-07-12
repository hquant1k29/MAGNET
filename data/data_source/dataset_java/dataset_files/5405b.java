public class GPTCloneBench  {

 public static void main (String args [])  {
	
    IdentityHashMap< String, Integer > ihm = new IdentityHashMap< String, Integer > ();
		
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
					
                if (ihm.size () > 0 && ihm.containsKey (nextElement))  {
					
                    int val = 0;
						
                    if (ihm.get (nextElement) != null)  {
						
                        val = (Integer) ihm.get (nextElement);
							
                        val = val + 1;
							
                    
						}
                    ihm.put (nextElement, val);
						
                
					} else  {
					
                    ihm.put (nextElement, 1);
						
                
					}
            
				}
        
			}
        for (Map.Entry < String, Integer > entry : ihm.entrySet ())  {
			
            System.out.println (entry.getKey () + " : " + entry.getValue ());
				
        
			}
    
		} catch (FileNotFoundException e)  {
		
        e.printStackTrace ();
			
    
		} catch (IOException e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}