public class GPTCloneBench  {

public ResponseEntity<?> match(@PathVariable String matchId,@RequestBody String body, HttpServletRequest request, HttpServletResponse response)  {
	
    Optional<Product> productOptional = productService.getProductById(request.getParameter("productId"));
		
    if(productOptional.isPresent())  {
		
        return new ResponseEntity<>(productOptional.get(), HttpStatus.OK);
			
    
		} else  {
		
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
			
    
		}

	}


}