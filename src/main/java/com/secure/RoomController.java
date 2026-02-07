package com.secure;

import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rooms")
public class RoomController {

	@PostMapping
	//@PreAuthorize("hasRole('ADMIN')")
	@PreAuthorize("hasAuthority('ROOM_ADD')")
	public String addRoom() {
		return "Room is added";
	}

	@GetMapping("/{id}")
	/*
	 * @PreAuthorize("hasAnyRole('ADMIN','STAFF','GUEST')")
	 * 
	 * @PostAuthorize("returnObject.assignTo==authentication.name")
	 */
	@PreAuthorize("hasAuthority('ROOM_VIEW')")
	public Room getRoombyId(@PathVariable Long id) {
		
		return new Room(id,"parvez");
	}

	@GetMapping
	//@PreAuthorize("hasAnyRole('ADMIN','STAFF')")
	@PreAuthorize("hasAuthority('ROOM_VIEW_ALL')")
	public String getallRoom() {
		return "All Room";
	}
}
