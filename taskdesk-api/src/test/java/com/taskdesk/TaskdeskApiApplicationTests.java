package com.taskdesk;

import com.taskdesk.api.dto.TicketRequest;
import com.taskdesk.api.dto.TicketResponse;
import com.taskdesk.api.dto.CommentRequest;
import com.taskdesk.api.dto.CommentResponse;
import com.taskdesk.service.TicketService;
import com.taskdesk.service.CommentService;
import com.taskdesk.model.TicketStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class TaskdeskApiApplicationTests {
	@Autowired
	private TicketService ticketService;

	@Autowired
	private CommentService commentService;

	@Test
	void completeTicketWorkflow() {

		// 1. Create a ticket
		TicketRequest ticketRequest = new TicketRequest(
				"Integration test ticket",
				"Testing the complete ticket workflow",
				"OPEN",
				"HIGH",
				1,
				null
		);

		TicketResponse createdTicket =
				ticketService.createTicket(ticketRequest);

		assertNotNull(createdTicket);
		assertEquals("Integration test ticket", createdTicket.title());
		assertEquals("OPEN", createdTicket.status());

		Integer ticketId = createdTicket.id();

		// 2. Assign an agent (user ID 3)
		TicketResponse assignedTicket =
				ticketService.updateAssignee(ticketId, 3);

		assertEquals(3, assignedTicket.assigneeId());

		// 3. Add a comment (author ID 1)
		CommentRequest commentRequest = new CommentRequest(
				"Agent is investigating this issue.",
				1
		);

		CommentResponse comment =
				commentService.addComment(ticketId, commentRequest);

		assertNotNull(comment);

		// 4. Move ticket from OPEN to IN_PROGRESS
		TicketResponse inProgressTicket =
				ticketService.updateStatus(
						ticketId,
						TicketStatus.IN_PROGRESS
				);

		assertEquals("IN_PROGRESS", inProgressTicket.status());

		// 5. Move ticket from IN_PROGRESS to RESOLVED
		TicketResponse resolvedTicket =
				ticketService.updateStatus(
						ticketId,
						TicketStatus.RESOLVED
				);

		assertEquals("RESOLVED", resolvedTicket.status());

		// 6. Verify final ticket state
		TicketResponse finalTicket =
				ticketService.getTicketById(ticketId);

		assertEquals(ticketId, finalTicket.id());
		assertEquals("RESOLVED", finalTicket.status());
		assertEquals(3, finalTicket.assigneeId());
	}
	@Test
	void contextLoads() {
	}
}

