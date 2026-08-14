/*
 * Derived from BleachHack's Notebot under the GNU GPL v3 or later.
 */
package net.skeleton.notebot.client.song;

public final class Note {
	private final int pitch;
	private final int instrument;

	public Note(int pitch, int instrument) {
		if (pitch < 0 || pitch > 24) {
			throw new IllegalArgumentException("Pitch must be between 0 and 24: " + pitch);
		}
		if (instrument < 0) {
			throw new IllegalArgumentException("Instrument must not be negative: " + instrument);
		}
		this.pitch = pitch;
		this.instrument = instrument;
	}

	public int pitch() {
		return pitch;
	}

	public int instrument() {
		return instrument;
	}

	@Override
	public boolean equals(Object object) {
		if (this == object) return true;
		if (!(object instanceof Note)) return false;
		Note other = (Note)object;
		return pitch == other.pitch && instrument == other.instrument;
	}

	@Override
	public int hashCode() {
		return 31 * pitch + instrument;
	}

	@Override
	public String toString() {
		return "Note[pitch=" + pitch + ", instrument=" + instrument + "]";
	}
}
