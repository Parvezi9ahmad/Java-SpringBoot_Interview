package com.examples.mainclasses;

public class ListAwards {

	private int noofawrds;

	public ListAwards(int noofawrds) {
		
		this.noofawrds = noofawrds;
	}

	public int getNoofawrds() {
		return noofawrds;
	}

	public void setNoofawrds(int noofawrds) {
		this.noofawrds = noofawrds;
	}

	@Override
	public String toString() {
		return "ListAwards [noofawrds=" + noofawrds + "]";
	}
}
