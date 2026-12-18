package com.gmmapowell.psfRust;

import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class ConvertPSF {
	public static void main(String[] args) {
		if (args.length == 0) {
			System.out.println("Usage: ConvertPSF rustdir psfFile ...");
			System.exit(1);
		}
		
		ConvertPSF main = new ConvertPSF(new File(args[0]));
		for (int i=1;i<args.length;i++) {
			try {
				main.convert(new File(args[i]));
			} catch (Throwable t) {
				System.out.println("Error converting " + args[i] + ": " + t.getMessage());
			}
		}
	}
	
	public ConvertPSF(File outdir) {
		// TODO Auto-generated constructor stub
	}

	private void convert(File in) throws IOException {
		PSFInput pi = readPSF(in);
		// TODO: write to rust: pi.writeRust(new File(outdir, in.name()));
	}

	private PSFInput readPSF(File in) throws IOException {
		try (DataInputStream is = new DataInputStream(new FileInputStream(in))) {
			PSFInput pi = new PSFInput();
			int magic = is.readInt();
			if (magic != 0x72b54a86) {
				throw new RuntimeException("invalid magic number: " + Integer.toHexString(magic));
			}
			int version = readLSBInt(is);
			if (version != 0) {
				throw new RuntimeException("cannot handle non-standard v2 version: " + version);
			}
			int hdrsize = readLSBInt(is);
			if (hdrsize != 32) {
				throw new RuntimeException("cannot handle non-standard header size: " + hdrsize);
			}
			int flags = readLSBInt(is);
			boolean hasUnicode = (flags & 0x1) == 0x1;
			System.out.println("has unicode: " + hasUnicode);
			int nglyphs = readLSBInt(is);
			System.out.println("#glyphs = " + nglyphs);
			int gbytes = readLSBInt(is);
			System.out.println("#bytes/glyph = " + gbytes);
			int ht = readLSBInt(is);
			int wid = readLSBInt(is);
			System.out.println("glyph size = " + ht + "*" + wid);
			
			byte[] gbuf = new byte[gbytes]; 
			for (int g=0;g<nglyphs;g++) {
				is.read(gbuf);
				// TODO: parse glyph
			}
			
			int bi;
			int cnt = 0;
			while ((bi = is.read()) != -1) {
				System.out.print(Integer.toHexString(bi) + " ");
				if (bi == 255) {
					System.out.println();
					cnt++;
				} else {
//					String ch = is.readUTF();
//					System.out.print(ch + " ");
				}
			}
			System.out.println();
			System.out.println("unicode = " + cnt);
			
			return pi ;
		}
	}

	private int readLSBInt(DataInputStream is) throws IOException {
		byte[] buf = new byte[4];
		is.read(buf);
		return (buf[0] & 0xff) | (buf[1] & 0xff) << 8 | (buf[2] & 0xff) << 16 | buf[3] << 24;
	}

}
