public class GPTCloneBench  {

private void redesign(HSSFRow previousRow, XSSFRow updatedRow)  {
	
    XSSFCell updatedCell;
		
    updatedRow.setHeight(previousRow.getHeight());
		
    if (previousRow.getRowStyle() != null)  {
		
        Integer hash = previousRow.getRowStyle().hashCode();
			
        if (!styleMap.containsKey(hash))  {
			
            this.redesign(hash, previousRow.getRowStyle(), this.newWorkbook.createCellStyle());
				
        
			}
        updatedRow.setRowStyle(this.styleMap.get(hash));
			
    
		}
    for (Cell cell : previousRow)  {
		
        updatedCell = updatedRow.createCell(cell.getColumnIndex(), cell.getCellType());
			
        this.redesign((HSSFCell) cell, updatedCell);
			
    
		}
    this.lastColNum = Math.max(this.lastColNum, previousRow.getLastCellNum());
		

	}


}