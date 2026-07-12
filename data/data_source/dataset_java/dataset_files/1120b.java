public class GPTCloneBench  {

private void transform (HSSFWorkbook workbookOld, XSSFWorkbook workbookNew, Integer hash, HSSFCellStyle styleOld, XSSFCellStyle styleNew)  {
	
    styleNew.setBorderBottom (styleOld.getBorderBottom ());
		
    styleNew.setBorderLeft (styleOld.getBorderLeft ());
		
    styleNew.setBorderRight (styleOld.getBorderRight ());
		
    styleNew.setBorderTop (styleOld.getBorderTop ());
		
    styleNew.setDataFormat (this.transform (workbookOld, workbookNew, styleOld.getDataFormat ()));
		
    styleNew.setFillBackgroundColor (styleOld.getFillBackgroundColor ());
		
    styleNew.setFillForegroundColor (styleOld.getFillForegroundColor ());
		
    styleNew.setFillPattern (styleOld.getFillPattern ());
		
    styleNew.setHidden (styleOld.getHidden ());
		
    styleNew.setIndention (styleOld.getIndention ());
		
    styleNew.setLocked (styleOld.getLocked ());
		
    this.styleMap.put (hash, styleNew);
		

	}


}