package net.skeleton.notebot.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.skeleton.notebot.client.song.Note;

import java.util.List;

public final class InstrumentSupport {
	private static final NoteBlockInstrument[] INSTRUMENTS = NoteBlockInstrument.values();

	private InstrumentSupport() {
	}

	public static NoteBlockInstrument instrument(int ordinal) {
		if (ordinal < 0 || ordinal >= INSTRUMENTS.length) {
			return NoteBlockInstrument.HARP;
		}
		return INSTRUMENTS[ordinal];
	}

	public static String name(int ordinal) {
		return instrument(ordinal).getSerializedName();
	}

	public static ItemStack icon(int ordinal) {
		Item item;
		switch (instrument(ordinal)) {
			case HARP: item = Items.DIRT; break;
			case BASEDRUM: item = Items.STONE; break;
			case SNARE: item = Items.SAND; break;
			case HAT: item = Items.GLASS; break;
			case BASS: item = Items.OAK_WOOD; break;
			case FLUTE: item = Items.CLAY; break;
			case BELL: item = Items.GOLD_BLOCK; break;
			case GUITAR: item = Items.WHITE_WOOL; break;
			case CHIME: item = Items.PACKED_ICE; break;
			case XYLOPHONE: item = Items.BONE_BLOCK; break;
			case IRON_XYLOPHONE: item = Items.IRON_BLOCK; break;
			case COW_BELL: item = Items.SOUL_SAND; break;
			case DIDGERIDOO: item = Items.PUMPKIN; break;
			case BIT: item = Items.EMERALD_BLOCK; break;
			case BANJO: item = Items.HAY_BLOCK; break;
			case PLING: item = Items.GLOWSTONE; break;
			default: item = Items.NOTE_BLOCK;
		}
		return new ItemStack(item);
	}

	public static void preview(List<Note> notes) {
		Minecraft client = Minecraft.getInstance();
		for (Note note : notes) {
			NoteBlockInstrument instrument = instrument(note.instrument());
			float pitch = (float)Math.pow(2.0, (note.pitch() - 12) / 12.0);
			client.getSoundManager().play(SimpleSoundInstance.forUI(instrument.getSoundEvent(), pitch, 0.8F));
		}
	}
}
