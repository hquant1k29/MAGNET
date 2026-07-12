public class GPTCloneBench  {

private void changeRow (HSSFRow oldRow, XSSFRow newRow)  {
	
    XSSFCell newCell;
		
    newRow.setHeight (oldRow.getHeight ());
		
    if (oldRow.getRowStyle () != null)  {
		
        Integer hashKey = oldRow.getRowStyle ().hashCode ();
			
        if (! this.styles.containsKey (hashKey)) this.changeRow (hashKey, oldRow.getRowStyle (), this.workbookNew.createCellStyle ());
			
        newRow.setRowStyle (this.styles.get (hashKey));
			
    
		}
    oldRow.cellIterator().forEachRemaining(cell ->  {
		
        newCell = newRow.createCell (cell.getColumnIndex (), cell.getCellType ());
			
        this.changeRow ((HSSFCell) cell, newCell);
			
    
		});
		
    this.largestColumn = Math.max (this.largestColumn, oldRow.getLastCellNum ());
		

	}


}