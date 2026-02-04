package com.examples.mainclasses;

public class Ranking {
	
	int bowling;
	int batting;
	public Ranking(int bowling, int batting) {
		
		this.bowling = bowling;
		this.batting = batting;
	}
	public int getBowling() {
		return bowling;
	}
	public void setBowling(int bowling) {
		this.bowling = bowling;
	}
	public int getBatting() {
		return batting;
	}
	@Override
	public String toString() {
		return "Ranking [bowling=" + bowling + ", batting=" + batting + "]";
	}
	public void setBatting(int batting) {
		this.batting = batting;
	}
	
	

}
