public class GPTCloneBench  {

 public static void main (String args [])  {
	
    WeakHashMap< String, Integer > whm = new WeakHashMap< String, Integer > ();
		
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
					
                if (whm.size () > 0 && whm.containsKey (nextElement))  {
					
                    int val = 0;
						
                    if (whm.get (nextElement) != null)  {
						
                        val = (Integer) whm.get (nextElement);
							
                        val = val + 1;
							
                    
						}
                    whm.put (nextElement, val);
						
                
					} else  {
					
                    whm.put (nextElement, 1);
						
                
					}
            
				}
        
			}
        for (Map.Entry < String, Integer > entry : whm.entrySet ())  {
			
            System.out.println (entry.getKey () + " : " + entry.getValue ());
				
        
			}
    
		} catch (FileNotFoundException e)  {
		
        e.printStackTrace ();
			
    
		} catch (IOException e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}