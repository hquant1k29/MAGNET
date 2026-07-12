public class GPTCloneBench  {

private void transform(HSSFRow rowOld, XSSFRow rowNew)  {
	
    rowNew.setHeight(rowOld.getHeight());
		
    Integer styleHash = (rowOld.getRowStyle() != null ? rowOld.getRowStyle().hashCode() : null);
		
    
    if (styleHash != null && !styleMap.containsKey(styleHash))
        this.transform(styleHash, rowOld.getRowStyle(), this.workbookNew.createCellStyle());
		
    if (styleHash != null)
        rowNew.setRowStyle(styleMap.get(styleHash));
		    for (Cell cell : rowOld)  {
		
        XSSFCell cellNew = rowNew.createCell(cell.getColumnIndex(), cell.getCellType());
			
        if (cellNew != null)
            this.transform((HSSFCell) cell, cellNew);
			
    
		}    lastColumn = Math.max(lastColumn, rowOld.getLastCellNum());
		

	}


}