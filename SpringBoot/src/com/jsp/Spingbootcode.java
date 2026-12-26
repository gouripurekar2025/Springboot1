package com.jsp;

import jakarta.validation.Valid; 
import jakarta.validation.constraints.NotNull; 
import jakarta.validation.constraints.Positive; 
import org.springframework.http.ResponseEntity; 
import org.springframework.web.bind.annotation.*; 
import java.net.URI; 
@RestController 
@RequestMapping("/loans") 
public class LoanController {   
	private final LoanService loanService;    
	public LoanController(LoanService loanService) {       
		this.loanService = loanService;    }   
	public record LoanRequest(@NotNull @Positive Long memberId,@NotNull @Positive Long bookId) {
		
	}  
	@PostMapping   
	public ResponseEntity<LoanDto> create(@Valid @RequestBody LoanRequest request) 
	{        
		LoanDto loan = loanService.create(request.memberId(), request.bookId());    
		return ResponseEntity.created(URI.create("/loans/" + loan.id())).body(loan);    }
	@ExceptionHandler(BookOrMemberNotFoundException.class)   
	public ResponseEntity<Void> notFound() 
	{        return ResponseEntity.notFound().build();    } 
	@ExceptionHandler(LoanConflictException.class)    
	public ResponseEntity<Void> conflict() {        
		return ResponseEntity.status(409).build();   
		} 
	}