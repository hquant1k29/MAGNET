public class GPTCloneBench  {

private void transform (HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, Integer hash, HSSFCellStyle styleOld, XSSFCellStyle styleNew)  {
	
    styleNew.setAlignment (styleOld.getAlignment ());
		
    styleNew.setBorderBottom (styleOld.getBorderBottom ());
		
    styleNew.setBorderLeft (styleOld.getBorderLeft ());
		
    styleNew.setBorderTop (styleOld.getBorderTop ());
		
    styleNew.setDataFormat (this.transform (workbookOld, workbookNew, styleOld.getDataFormat ()));
		
    styleNew.setFillBackgroundColor (styleOld.getFillBackgroundColor ());
		
    styleNew.setFillForegroundColor (styleOld.getFillForegroundColor ());
		
    styleNew.setFont (this.transform (workbookNew, styleOld.getFont (workbookOld)));
		
    styleNew.setHidden (styleOld.getHidden ());
		
    styleNew.setLocked (styleOld.getLocked ());
		
    this.styleMap.put (hash, styleNew);
		

	}


}