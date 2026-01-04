package com.prasad.mixconfiguration.mixconfiguration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Desktop {
	@Autowired
	private Keyboard keyboard;
	
	public Keyboard getKeyboard() {
		return keyboard;
	}

	public void setKeyboard(Keyboard keyboard) {
		this.keyboard = keyboard;
	}

	void desktop() {
		keyboard.keyboard();
		System.out.println("Desktop Class...");
	}
}
