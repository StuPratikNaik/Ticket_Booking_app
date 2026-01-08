package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/tickets")
public class TicketController {
	@Autowired
	private TicketService ticketservice;
	@PostMapping("/create")
	public Ticket createticket(@RequestBody Ticket Ticketobj)
	{
		return ticketservice.CreateTicket(Ticketobj);
	}
	@GetMapping("/a")
	public Iterable<Ticket> GetAll()
	{
		return ticketservice.GetAllTicket();
	}
	@GetMapping(value="/{ticketid}")
	public Ticket GetTicket(@PathVariable("ticketid")Integer ticketid)
	{
		return ticketservice.GetTicket(ticketid);
	}
	@DeleteMapping(value="{ticketid}")
	public void deleteTicket(@PathVariable("ticketid")Integer ticketid)
	{
		ticketservice.deleteTicket(ticketid);
	}
	@PutMapping(value="/{ticketid}")
	public Ticket updateTicket(
	        @PathVariable Integer ticketid,
	        @RequestBody Ticket ticketobj) {

	    return ticketservice.updateTicket(ticketid, ticketobj);
	}
	
}

