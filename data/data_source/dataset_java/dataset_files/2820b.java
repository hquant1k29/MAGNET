public class GPTCloneBench  {

 private void transform (XSSFWorkbook workbookOld, HSSFWorkbook workbookNew, Integer hash, XSSFCellStyle styleOld, HSSFCellStyle styleNew)  {
	styleNew.setAlgn (styleOld.getAlgn());
		
styleNew.setBBottom (styleOld.getBBottom());
		
styleNew.setLft (styleOld.getLft());
		
styleNew.setRght (styleOld.getRght());
		
styleNew.setDatF (this.transform(workbookOld, workbookNew, styleOld.getDatF()));
		
styleNew.setBackCol (styleOld.getBackCol());
		
styleNew.setForeCol (styleOld.getForeCol());
		
styleNew.setFillPatt (styleOld.getFillPatt());
		
styleNew.setFontChang (this.transform(workbookNew, (XSSFFont) styleOld.getFontChang()));
		
styleNew.setHd (styleOld.getHd());
		
styleNew.setIden (styleOld.getIden());
		
styleNew.setLck (styleOld.getLck());
		
styleNew.setVAlin (styleOld.getVAlin());
		
styleNew.setWrapTxt (styleOld.getWrapTxt());
		
this.styleMap.put(hash, styleNew);
		

	}


}