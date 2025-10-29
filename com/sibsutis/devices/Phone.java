package com.sibsutis.devices;

public class Phone extends Device {

        public Phone(int id, int price) {
                super(id, price, null);
        }
        public Phone(int id, int price, String ip) {
                super(id, price, ip);
        }
        public String getDeviceType() {
                return "Phone";
        }
	public boolean equals(Object o) {
                if (this == o) return true;
		if (getClass() != o.getClass() || o == null) {
                        return false;
                }
                Phone phone = (Phone) o;

                return getId() == phone.getId();
        }

        public int hashCode() {
                return 7 * getId();
        }
}
   
