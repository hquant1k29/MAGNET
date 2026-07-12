public class GPTCloneBench  {

public ResponseEntity<?> match(@PathVariable String matchId, @RequestBody String body, HttpServletRequest request, HttpServletResponse response)  {
	
    try  {
		
        Product p = productService.getProduct(request.getAttribute("productId").toString());
			
        return ResponseEntity.ok(p);
			
    
		} catch (ProductException e)  {
		
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
			
    
		}

	}


}