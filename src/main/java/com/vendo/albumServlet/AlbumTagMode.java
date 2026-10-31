//AlbumTagMode.java

package com.vendo.albumServlet;

import java.util.*;

//import org.apache.logging.log4j.*;


public enum AlbumTagMode {
	TagIn ("In"),
	TagOut ("Out"),
	TagOff ("Off");

	///////////////////////////////////////////////////////////////////////////
	AlbumTagMode (String name) {
		value = new AlbumStringPair (name, "tag" + name.replaceAll("\\W", ""));
	}

	///////////////////////////////////////////////////////////////////////////
	public String getName () {
		return value.getName ();
	}

	///////////////////////////////////////////////////////////////////////////
	public String getSymbol () {
		return value.getSymbol ();
	}

	///////////////////////////////////////////////////////////////////////////
	private static void init () {
		if (values == null) {
			List<AlbumStringPair> arrayList = new ArrayList<> ();

			for (AlbumTagMode ff : values ()) {
				arrayList.add (new AlbumStringPair (ff.getName (), ff.getSymbol ()));
			}

			values = arrayList.toArray (new AlbumStringPair[] {});
		}
	}

	///////////////////////////////////////////////////////////////////////////
	public static AlbumStringPair[] getValues () {
		init ();

		return values;
	}

	///////////////////////////////////////////////////////////////////////////
	public static AlbumTagMode getValue (String symbol) {
		//brute-force method
		for (AlbumTagMode ff : values ()) {
			if (ff.getSymbol ().equals (symbol)) {
				return ff;
			}
		}

		throw new IllegalArgumentException("AlbumTagMode: invalid value \"" + symbol + "\"");
	}


	//members
	private final AlbumStringPair value;

	private static AlbumStringPair[] values;

//	private static Logger _log = LogManager.getLogger ();
}
