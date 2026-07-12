public class GPTCloneBench  {

private void migrate(HSSFRow oldRow, XSSFRow newRow)  {
	
    XSSFCell cell;
		
    newRow.setHeight(oldRow.getHeight());
		
    if (oldRow.getRowStyle() != null)  {
		
        int key = oldRow.getRowStyle().hashCode();
			
        if (!styleMap.containsKey(key))  {
			
            this.migrate(key, oldRow.getRowStyle(), this.newWorkbook.createCellStyle());
				
        
			}
        newRow.setRowStyle(this.styleMap.get(key));
			
    
		}
    Iterator<Cell> cells = oldRow.iterator();
		
    while(cells.hasNext()) {
		
        Cell eachCell = cells.next();
			
        cell = newRow.createCell(eachCell.getColumnIndex(), eachCell.getCellType());
			
        this.migrate((HSSFCell) eachCell, cell);
			
    
		}
    this.lastColumnIndex = Math.max(this.lastColumnIndex, oldRow.getLastCellNum());
		

	}


}