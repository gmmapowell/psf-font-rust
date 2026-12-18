package com.gmmapowell.psfRust;

public class PSFInput {
	private final Glyph[] glyphs;
	private final int ht;
	private final int wid;
	private final int xbs;

	public PSFInput(int nglyphs, int ht, int wid) {
		this.ht = ht;
		this.wid = wid;
		xbs = (wid+7)/8;
		glyphs = new Glyph[nglyphs];
	}

	public void registerGlyph(int g, byte[] gbuf) {
		if (glyphs[g] == null) {
			glyphs[g] = new Glyph();
		}
		glyphs[g].bindGlyph(gbuf);
	}

	public void bindUnicode(int g, char c) {
		if (glyphs[g] == null) {
			glyphs[g] = new Glyph();
		}
		glyphs[g].addUnicode(c);
	}

	public void dump() {
		for (Glyph g : glyphs) {
			g.dump(ht, wid, xbs);
		}
	}

}