package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TicketService {
	@Autowired
	private TicketDeo ticketdeo;
	public Ticket CreateTicket(Ticket ticketobj)
	{
		return ticketdeo.save(ticketobj);
	}
	public Iterable<Ticket> GetAllTicket()
	{
		return ticketdeo.findAll();	
	}
	public Ticket GetTicket(Integer ticketId)
	{
		return ticketdeo.findById(ticketId).orElse(new Ticket());
	}
	public void deleteTicket(Integer ticketId)
	{
		ticketdeo.deleteById(ticketId);
	}
	public Ticket updateTicket(Integer ticketid, Ticket newTicketData)
	{
		Ticket existingTicket = ticketdeo.findById(ticketid).get();
		
		existingTicket.setPassengername(newTicketData.getPassengername());
		existingTicket.setSourcestation(newTicketData.getSourcestation());
	    existingTicket.setDestinationstation(newTicketData.getDestinationstation());
	    existingTicket.setEmail(newTicketData.getEmail());	
	    
	    return ticketdeo.save(existingTicket);	
	    
	}
}
