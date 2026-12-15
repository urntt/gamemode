package com.urntt.gamemode.mixin;

import com.urntt.gamemode.command.ClientGameModeCommands;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.commands.SuggestionBox;
import net.minecraft.network.protocol.game.ClientboundCommandsPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Adds the mod's command nodes to the command tree the server sends, so the chat suggests and highlights
 * {@code /gamemode <mode> @c} and {@code /gamemode @c} like server commands. The tree is replaced with every commands
 * packet, which can arrive during configuration as well as in game, so the nodes are added each time. Running the
 * commands is up to {@link ClientPacketListenerMixin}; these nodes only serve the chat.
 */
@Mixin(ClientCommonPacketListenerImpl.class)
public abstract class ClientCommonPacketListenerImplMixin {
	@Shadow
	protected SuggestionBox commandSuggestions;

	@Inject(method = "handleCommands", at = @At("TAIL"))
	private void gamemode$addCommandNodes(final ClientboundCommandsPacket packet, final CallbackInfo ci) {
		ClientGameModeCommands.addTo(((CommandBoxAccessor) this.commandSuggestions).gamemode$dispatcher());
	}
}
