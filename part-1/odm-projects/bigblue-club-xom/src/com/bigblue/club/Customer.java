package com.bigblue.club;

import com.bigblue.club.types.ClubMemberType;
import com.bigblue.club.types.LoyaltyStatusType;

public class Customer {
	private boolean isClubMember;
	private boolean isActiveMilitary;
	private boolean isBigBlueBankCreditCardHolder;
	private LoyaltyStatusType status;

	private ClubMemberType clubMemberType;
	private boolean isDeepBlueSkyMember;

	public boolean isClubMember() {
		return isClubMember;
	}

	public void setClubMember(boolean isClubMember) {
		this.isClubMember = isClubMember;
	}

	public boolean isActiveMilitary() {
		return isActiveMilitary;
	}

	public void setActiveMilitary(boolean isActiveMilitary) {
		this.isActiveMilitary = isActiveMilitary;
	}

	public boolean isBigBlueBankCreditCardHolder() {
		return isBigBlueBankCreditCardHolder;
	}

	public void setBigBlueBankCreditCardHolder(boolean isBigBlueBankCreditCardHolder) {
		this.isBigBlueBankCreditCardHolder = isBigBlueBankCreditCardHolder;
	}

	public LoyaltyStatusType getStatus() {
		return status;
	}

	public void setStatus(LoyaltyStatusType status) {
		this.status = status;
	}

	public ClubMemberType getClubMemberType() {
		return clubMemberType;
	}

	public void setClubMemberType(ClubMemberType clubMemberType) {
		this.clubMemberType = clubMemberType;
	}

	public boolean isDeepBlueSkyMember() {
		return isDeepBlueSkyMember;
	}

	public void setDeepBlueSkyMember(boolean isDeepBlueSkyMember) {
		this.isDeepBlueSkyMember = isDeepBlueSkyMember;
	}
}
