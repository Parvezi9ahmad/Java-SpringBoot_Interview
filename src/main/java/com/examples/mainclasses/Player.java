package com.examples.mainclasses;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public final class Player {
	final private String name;
	final private int age;
	final private String team;
	private final Ranking ranking;
	private final List<ListAwards> awards;

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getTeam() {
		return team;
	}

	public Ranking getRanking() {
		Ranking ranking1 = new Ranking(ranking.getBatting(), ranking.getBowling());
		return ranking1;
	}

	public List<ListAwards> getAwards() {
		return awards;
	}

	public Player(String name, int age, String team, Ranking ranking,List<ListAwards> awards) {

		this.name = name;
		this.age = age;
		this.team = team;
		Ranking ranking1 = new Ranking(ranking.getBatting(), ranking.getBowling());
		this.ranking = ranking1;
		this.awards=(awards==null)?List.of()
                : awards.stream()
                .map(a -> new ListAwards(a.getNoofawrds()))
                .collect(Collectors.toUnmodifiableList());
	}

	public void getDetails() {
		System.out
				.println("Name:" + this.name + " Age:" + this.age + " Team:" + this.team + " Ranking:" + this.ranking+" Awards:"+awards);
	}
}
