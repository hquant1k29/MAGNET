public class GPTCloneBench  {

 private void transform (XSSFWorkbook workbookOld, HSSFWorkbook workbookNew, Integer hash, XSSFCellStyle styleOld, HSSFCellStyle styleNew)  {
	
    styleNew.setAlignment (styleOld.getAlignment ());
		
    styleNew.setBorderBottom (styleOld.getBorderBottom ());
		
    styleNew.setBorderTop (styleOld.getBorderTop ());
		
    styleNew.setDataFormat (this.transform (workbookOld, workbookNew, styleOld.getDataFormat ()));
		
    styleNew.setFillBackgroundColor (styleOld.getFillBackgroundColor ());
		
    styleNew.setFillForegroundColor (styleOld.getFillForegroundColor ());
		
    styleNew.setFillPattern (styleOld.getFillPattern ());
		
    styleNew.setFont (this.transform (workbookNew, (XSSFFont) styleOld.getFont ()));
		
    styleNew.setHidden (styleOld.getHidden ());
		
    styleNew.setIndention (styleOld.getIndention ());
		
    styleNew.setVerticalAlignment (styleOld.getVerticalAlignment ());
		
    styleNew.setWrapText (styleOld.getWrapText ());
		
    this.styleMap.put (hash, styleNew);
		

	}


}