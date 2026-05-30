package me.sanyasho.iplogger.mixins;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import me.sanyasho.iplogger.IPLogger;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.NetworkManager;
import net.minecraft.util.IChatComponent;

// Mixin target
import net.minecraft.network.NetHandlerPlayServer;

@Mixin( NetHandlerPlayServer.class )
public abstract class MixinNetHandlerPlayServer
{
	@Shadow
	public NetworkManager netManager;

	@Shadow
	public EntityPlayerMP playerEntity;

	@Inject(
		method = "onDisconnect",
		at = @At( 
			value = "INVOKE",
			target = "Lnet/minecraft/server/management/ServerConfigurationManager;sendChatMsg(Lnet/minecraft/util/IChatComponent;)V",
			shift = At.Shift.AFTER
		)
	)
	private void onDisconnect( IChatComponent reason, CallbackInfo ci )
	{
		IPLogger.sendPlayerIPToChat( this.playerEntity, this.netManager );
	}
}
