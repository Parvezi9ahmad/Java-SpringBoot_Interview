package com.examples.mainclasses;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class playerTest {

	public static void main(String[] args) {
		Ranking r1 = new Ranking(1, 10);
		ListAwards award1 = new ListAwards(1);
		ListAwards award2 = new ListAwards(2);
		List<ListAwards> awards = Arrays.asList(award1, award2);
		Player p1 = new Player("Maxwell", 34, "RCB", r1, awards);
		p1.getDetails();
		award1.setNoofawrds(5);
		r1.setBowling(9);
		p1.getDetails();
		

	}
}
