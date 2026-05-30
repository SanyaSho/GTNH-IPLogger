package me.sanyasho.iplogger;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import cpw.mods.fml.common.Mod;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.NetworkManager;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;

@Mod( modid = IPLogger.MODID, version = "1.0", name = "IPLogger", acceptedMinecraftVersions = "[1.7.10]", acceptableRemoteVersions = "*" )
public class IPLogger
{
	public static final String MODID = "iplogger";

	public static final Logger LOG = LogManager.getLogger( MODID );
	
	public static void sendPlayerIPToChat( EntityPlayerMP player, NetworkManager netManager )
	{
		ChatComponentText text = new ChatComponentText( player.getCommandSenderName() + "'s IP: " + netManager.getSocketAddress() );
		text.getChatStyle().setColor( EnumChatFormatting.YELLOW );
		MinecraftServer.getServer().getConfigurationManager().sendChatMsg( text );
	}
}
