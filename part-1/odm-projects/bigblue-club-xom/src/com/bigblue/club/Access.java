package com.bigblue.club;

import com.bigblue.club.types.AccessType;

public class Access implements Comparable<Access> {
	private AccessType accessType;
	private int numberOfGuests;
	private int rank = 0;

	public int getNumberOfGuests() {
		return numberOfGuests;
	}

	public void setNumberOfGuests(int numberOfGuests) {
		this.numberOfGuests = numberOfGuests;
	}

	public AccessType getAccessType() {
		return accessType;
	}

	public void setAccessType(AccessType accessType) {
		this.accessType = accessType;
	}

	public int getRank() {
		return rank;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}

	public void setPartialRank(int partialRank, int scale) {
		rank = rank + (partialRank * scale);
	}

	@Override
	public int compareTo(Access other) {
		return Integer.compare(this.rank, other.rank);
	}
}
