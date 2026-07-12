public class GPTCloneBench  {

 public Component getTableCellRendererComponent (JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int col)  {
	 Component c = super.getTableCellRendererComponent (table, value, isSelected, hasFocus, row, col);
		
        c.setBackground (Color.DARK_GRAY);
		
        c.setForeground (Color.WHITE);
		
        if(separatedVariable.equals("YOUR VALUE TO GREEN"))  {
		
            c.setBackground(Color.GREEN);
			
        
		} 
        else if(separatedValue.equals("YOUR VALUE TO YELLOW"))  {
		
            c.setBackground(Color.YELLOW);
			
        
		}
        else if (separatedValue.equals("YOUR VALUE TO RED"))  {
		
            c.setBackground(Color.RED);
			
        
		}
        return c;
		

	}


}