public class Duration {
	
	private int hours, minutes, seconds;
	
	public Duration(int hours, int minutes, int seconds) {
		int total = hours * 3600 + minutes * 60 + seconds;
		this.hours = total / 3600;
		this.minutes = total % 3600 / 60;
		this.seconds = total % 3600 % 60;
	}
	public Duration(int totalSeconds) {
		this(0, 0, totalSeconds);
	}
	public int getHours() {
		return hours;
	}
	public int getMinutes() {
		return minutes;
	}
	public int getSeconds() {
		return seconds;
	}
	public int getTotalSeconds() {
		return hours * 3600 + minutes * 60 + seconds;
	}
	public Duration add(Duration other) {
		Duration a = new Duration(hours, minutes, seconds);
		return new Duration(a.getTotalSeconds() + other.getTotalSeconds());
	}
	public void increment(int secs) {
		seconds += secs;
		hours = this.getTotalSeconds() / 3600;
		minutes = this.getTotalSeconds() % 3600 / 60;
		seconds = this.getTotalSeconds() % 3600 % 60;
	}
	public boolean equals(Duration other) {
		if (this.getTotalSeconds() == other.getTotalSeconds()) {
			return true;
		} else {
			return false;
	}
	}
	public String toString() {
		String convertedMinutes = "";
		String convertedSeconds = "";
		if (minutes < 10) {
			convertedMinutes = "0" + minutes;
		}
		if (seconds < 10) {
			convertedSeconds= "0" + seconds;
		}
		if (minutes < 10 && seconds > 10) {
		return hours + ":" + convertedMinutes + ":" + seconds;
		}
		if (minutes > 10 && seconds < 10) {
		return hours + ":" + minutes + ":" + convertedSeconds;
		}
		if (minutes < 10 && seconds < 10) {
		return hours + ":" + convertedMinutes + ":" + convertedSeconds;
		} else {
			return hours + ":" + minutes + ":" + seconds;
	}
}
}
