public class GPTCloneBench  {

private void transform (HSSFCell cellOld, XSSFCell cellNew)  {
	
    cellNew.setCellComment (cellOld.getCellComment ());
		
    calcCellStyle (cellOld, cellNew);
		
    processCellType (cellOld, cellNew);
		

	}


}