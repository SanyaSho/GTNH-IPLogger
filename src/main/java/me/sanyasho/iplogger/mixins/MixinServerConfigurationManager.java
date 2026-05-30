package me.sanyasho.iplogger.mixins;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import me.sanyasho.iplogger.IPLogger;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.network.NetworkManager;

// Mixin target
import net.minecraft.server.management.ServerConfigurationManager;

@Mixin( ServerConfigurationManager.class )
public class MixinServerConfigurationManager
{
	@Inject(
		method = "initializeConnectionToPlayer",
		at = @At( 
			value = "INVOKE",
			target = "Lnet/minecraft/server/management/ServerConfigurationManager;sendChatMsg(Lnet/minecraft/util/IChatComponent;)V",
			shift = At.Shift.AFTER
		)
	)
	private void initializeConnectionToPlayer( NetworkManager netManager, EntityPlayerMP player, NetHandlerPlayServer nethandlerplayserver, CallbackInfo ci )
	{
		IPLogger.sendPlayerIPToChat( player, netManager );
	}
}
