public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    Runnable run = () ->  {
		
        MediaTypes mt = new MediaTypes ();
			
        JPanel jPanel = new JPanel ();
			
        mt.createGui (jPanel);
			 
        JOptionPane.showMessageDialog (null, jPanel);
			
    
		};
    SwingUtilities.invokeLater (run);
		

	}


}