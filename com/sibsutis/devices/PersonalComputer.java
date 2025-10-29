package com.sibsutis.devices;

import java.util.Objects;

public class PersonalComputer extends Device {
	
	public PersonalComputer(int id, int price) {
		super(id, price, null);
	}
	public PersonalComputer(int id, int price, String ip) {
		super(id, price, ip);
	}
	public String getDeviceType() {
		return "PersonalComputer";
	}

	public boolean equals(Object o) {
		if (this == o) return true;
		if (getClass() != o.getClass() || o == null) {
			return false;
		}
		PersonalComputer computer = (PersonalComputer) o;
		
		return getId() == computer.getId();
	}

	public int hashCode() {
		return 3 * getId();
	}
}
