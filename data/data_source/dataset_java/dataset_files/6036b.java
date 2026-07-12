public class GPTCloneBench  {

public Component getTableCellRendererComponent (JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column)  {
	
    super.getTableCellRendererComponent (table, value, isSelected, hasFocus, row, column);
		
    setToolTipText ("Row " + row + " Column " + column + "\nUsed to display a 'Tip' for a Component.");
		
    return this;
		

	}


}