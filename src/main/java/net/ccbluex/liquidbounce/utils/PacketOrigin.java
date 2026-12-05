package net.ccbluex.liquidbounce.utils;

public enum PacketOrigin {
    SERVERSIDE,
    CLIENTSIDE,
    UNKNOWN;

    private static final PacketOrigin[] of;

    static {
        PacketOrigin[] packetOriginArray = new PacketOrigin[] {SERVERSIDE, CLIENTSIDE, UNKNOWN};

        of = packetOriginArray;
    }
}
