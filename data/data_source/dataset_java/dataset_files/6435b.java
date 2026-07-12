public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    SwingUtilities.invokeLater (new Runnable ()  {
		
        MediaTypes mt = new MediaTypes ();
			
        JPanel panel = new JPanel ();
			 
        @Override
        public void run ()  {
			
            mt.creategui (panel);
				
            JOptionPane.showMessageDialog (null, panel);
				
        
			}
    
		});
		

	}


}