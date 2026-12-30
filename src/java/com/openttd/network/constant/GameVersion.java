package com.openttd.network.constant;

public interface GameVersion {

    static final int MINOR_VERSION = 74;
    static final int PATCH_VERSION = 0;
    /* See .version */
    static final String OPENTTD = "jgrpp-0." + MINOR_VERSION + "." + PATCH_VERSION;
    /* See rev.cpp.in */
    static final long NEWGRF = 536898916;
}
