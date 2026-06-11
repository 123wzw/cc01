package com.hcl.vamsi.web.implementation;

import org.springframework.stereotype.Service;

@Service
public class CreateFloydsTriangle {

	/**
	 * Builds a Floyd's Triangle with the requested number of rows.
	 * Uses a local StringBuilder so concurrent/repeated requests don't
	 * share state on this singleton bean.
	 */
	public String createFT(int number) {
		StringBuilder fT = new StringBuilder();
		int count = 1;
		for (int i = 1; i <= number; i++) {
			for (int j = 0; j < i; j++) {
				fT.append(" ").append(count);
				count++;
			}
			fT.append("\n");
		}
		return fT.toString();
	}
}
