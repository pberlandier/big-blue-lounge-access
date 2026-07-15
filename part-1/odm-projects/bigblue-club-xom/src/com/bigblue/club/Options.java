package com.bigblue.club;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.bigblue.club.types.AccessType;

public class Options {
	private List<Access> accesses = new ArrayList<Access>();

	public List<Access> getAccesses() {
		return accesses;
	}

	public void setAccesses(List<Access> accesses) {
		this.accesses = accesses;
	}

	public void addAccess(AccessType accessType, int numberOfGuests) {
		Access access = new Access();
		access.setAccessType(accessType);
		access.setNumberOfGuests(numberOfGuests);

		accesses.add(access);
	}

	public Access getBestAccess() {
		if (!accesses.isEmpty()) {
			Collections.sort(this.accesses, Collections.reverseOrder());
			return accesses.get(0);
		} else {
			return null;
		}
	}
}
