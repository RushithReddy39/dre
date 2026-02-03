package com.google.dre.util;

import java.util.Comparator;

import com.google.dre.entity.MatchingUser;

public class SortByAgeDiffrenceAndMIC implements Comparator<MatchingUser> {

	@Override
	public int compare(MatchingUser o1, MatchingUser o2) {
		if (o1.getAgeDiffrence() > o2.getAgeDiffrence()) {
			return 1;
		} else if (o1.getAgeDiffrence() < o2.getAgeDiffrence()) {
			return -1;
		} else {
			if (o1.getMic() < o2.getMic()) {
				return 1;
			} else if (o1.getMic() > o2.getMic()) {
				return -1;
			}
		}
		return 0;
	}

}
