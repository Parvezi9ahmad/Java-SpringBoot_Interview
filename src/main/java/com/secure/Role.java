package com.secure;

import java.util.Set;

public enum Role {
	ROLE_ADMIN(Set.of(Permission.ROOM_ADD, Permission.ROOM_VIEW_ALL, Permission.ROOM_VIEW)),
	ROLE_STAFF(Set.of(Permission.ROOM_VIEW_ALL, Permission.ROOM_VIEW)),
	ROLE_GUEST(Set.of(Permission.ROOM_VIEW));

	private final Set<Permission> permissions;

	private Role(Set<Permission> permissions) {
		this.permissions = permissions;
	}

	public Set<Permission> getPermissions() {
		return permissions;
	}
}
