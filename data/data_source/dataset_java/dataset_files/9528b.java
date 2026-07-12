public class MainTen  {

    public static void main(String[] args)  {
	
        JFrame frame = new JFrame ("Weather Tracker");
		
        JPanel iconPanel = new JPanel ();
		
        JPanel grid = new JPanel (new GridLayout(3, 1));
		
        JButton weatherButton = new JButton ("Current Weather");
		
        JButton forecastButton = new JButton ("Forecast");
		
        JButton settingsButton = new JButton ("Settings");
		
        frame.getContentPane().add (iconPanel);
		
        iconPanel.add (weatherButton);
		
        iconPanel.add (forecastButton);
		
        iconPanel.add (settingsButton);
		
        grid.setBackground (Color.LIGHT_GRAY);
		
        frame.setLayout (new BorderLayout ());
		
        frame.getContentPane().add (grid, BorderLayout.CENTER);
		
        frame.getContentPane().add (iconPanel, BorderLayout.NORTH);
		
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		
        frame.pack ();
		
        frame.setLocationRelativeTo (null);
		
        frame.setVisible(true);
		
    
	}

}
