package com.gut;

public class Browser {
	private static Browser browser;

	private Browser() {
	}

	public static Browser getInstance() {
		if (browser == null) {
			browser = new Browser();
		}
		return browser;
	}

	public void disMsg() {
		System.out.println("Browser info!!!!");
	}

}

