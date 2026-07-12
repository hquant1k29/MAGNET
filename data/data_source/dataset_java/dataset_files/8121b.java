public class GPTCloneBench  {

private void translate(HSSFRow fromRow, XSSFRow toRow)  {
	
    XSSFCell toCell;
		
    toRow.setHeight(fromRow.getHeight());
		
    if (fromRow.getRowStyle() != null)  {
		
        Integer hashCode = fromRow.getRowStyle().hashCode();
			
        if (!this.styleContainer.containsKey(hashCode))
            this.translate(hashCode, fromRow.getRowStyle(), this.targetWorkbook.createCellStyle());
			
        toRow.setRowStyle(this.styleContainer.get(hashCode));
			
    
		}
    fromRow.forEach(cell ->  {
		
        toCell = toRow.createCell(cell.getColumnIndex(), cell.getCellType());
			
        this.translate((HSSFCell) cell, toCell);
			
    
		});
		
    this.lastColumnIdx = Math.max(this.lastColumnIdx, fromRow.getLastCellNum());
		

	}


}