public class GPTCloneBench  {

    private void transform (HSSFRow rowOld, XSSFRow rowNew)  {
	
        int colIndex;
		
        XSSFCell cellNew;
		
        rowNew.setHeight (rowOld.getHeight ());
		
        if (rowOld.getRowStyle () != null)  {
		
            Integer hash = rowOld.getRowStyle ().hashCode ();
			
            if (! this.styleMap.containsKey (hash)) this.transform (hash, rowOld.getRowStyle (), this.workbookNew.createCellStyle ());
			
            rowNew.setRowStyle (this.styleMap.get (hash));
			
        
		}
        for (colIndex = 0;
		 colIndex <= rowOld.getLastCellNum();
		 colIndex++)  {
		
            HSSFCell cell = rowOld.getCell(colIndex);
			
            cellNew = rowNew.createCell (cell.getColumnIndex (), cell.getCellType ());
			
            if (cellNew != null) this.transform (cell, cellNew);
			
        
		}
        this.lastColumn = Math.max (this.lastColumn, rowOld.getLastCellNum ());
		

	}


}