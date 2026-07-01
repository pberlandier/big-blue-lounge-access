package com.bigblue.club;

import com.bigblue.club.types.CabinType;
import com.bigblue.club.types.ZoneType;

public class Itinerary {
	private CabinType cabin;
	private ZoneType zone;

	public CabinType getCabin() {
		return cabin;
	}

	public void setCabin(CabinType cabin) {
		this.cabin = cabin;
	}

	public ZoneType getZone() {
		return zone;
	}

	public void setZone(ZoneType zone) {
		this.zone = zone;
	}

}
