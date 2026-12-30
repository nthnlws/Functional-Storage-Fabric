package com.koudesuk.functionalstorage.network;

import com.koudesuk.functionalstorage.FunctionalStorage;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

import java.util.HashMap;
import java.util.Map;

/**
 * Server to client: the server's common config, so capacities and ranges shown on the
 * client match what the server actually enforces.
 */
public record ConfigSyncPayload(Map<String, String> values) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<ConfigSyncPayload> TYPE = new CustomPacketPayload.Type<>(
            Identifier.fromNamespaceAndPath(FunctionalStorage.MOD_ID, "config_sync"));

    private static final StreamCodec<ByteBuf, Map<String, String>> VALUES_CODEC = ByteBufCodecs.map(
            HashMap::new, ByteBufCodecs.STRING_UTF8, ByteBufCodecs.STRING_UTF8);

    public static final StreamCodec<FriendlyByteBuf, ConfigSyncPayload> STREAM_CODEC = StreamCodec.of(
            (buf, payload) -> VALUES_CODEC.encode(buf, payload.values()),
            buf -> new ConfigSyncPayload(VALUES_CODEC.decode(buf)));

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
