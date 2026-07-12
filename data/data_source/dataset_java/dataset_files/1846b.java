public class GPTCloneBench  {

 public static void main (String args [])  {
	
    ArrayMap< String, Integer > am = new ArrayMap< String, Integer > ();
		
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
					
                if (am.size () > 0 && am.containsKey (nextElement))  {
					
                    int val = 0;
						
                    if (am.get (nextElement) != null)  {
						
                        val = (Integer) am.get (nextElement);
							
                        val = val + 1;
							
                    
						}
                    am.put (nextElement, val);
						
                
					} else  {
					
                    am.put (nextElement, 1);
						
                
					}
            
				}
        
			}
        for (Map.Entry < String, Integer > entry : am.entrySet ())  {
			
            System.out.println (entry.getKey () + " : " + entry.getValue ());
				
        
			}
    
		} catch (FileNotFoundException e)  {
		
        e.printStackTrace ();
			
    
		} catch (IOException e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}