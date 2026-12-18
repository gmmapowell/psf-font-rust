package com.gmmapowell.psfRust;

import java.util.Arrays;

public class Glyph {
	private byte[] gbuf;
	private char[] unicodes;

	public void bindGlyph(byte[] gbuf) {
		this.gbuf = Arrays.copyOf(gbuf, gbuf.length);
	}

	public void addUnicode(char c) {
		if (unicodes == null) {
			unicodes = new char[1];
		} else {
			unicodes = Arrays.copyOf(unicodes, unicodes.length+1);
		}
		unicodes[unicodes.length-1] = c;
	}

	public void dump(int ht, int wid, int xbs) {
		System.out.print("encoding:");
		for (char c : unicodes) {
			System.out.print(" " + c);
		}
		System.out.println();
		
		for (int y=0;y<ht;y++) {
			for (int x=0;x<wid;x++) {
				byte b = gbuf[y*xbs+x/8];
				int bi = (b << (x%8)) & 0x80;
				if (bi == 0x80) {
					System.out.print("%");
				} else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}

	}
}