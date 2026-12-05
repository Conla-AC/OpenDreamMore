package net.ccbluex.liquidbounce.utils.entity;

import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityPlayer;
import net.ccbluex.liquidbounce.api.minecraft.client.network.INetworkPlayerInfo;
import net.ccbluex.liquidbounce.api.minecraft.scoreboard.ITeam;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.modules.combat.NoFriends;
import net.ccbluex.liquidbounce.features.module.modules.misc.AntiBot;
import net.ccbluex.liquidbounce.features.module.modules.misc.MoreChecker;
import net.ccbluex.liquidbounce.features.module.modules.misc.Teams;
import net.ccbluex.liquidbounce.file.configs.FileManager;
import net.ccbluex.liquidbounce.injection.backend.EntityPlayerImplKt;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.entity.player.EntityPlayer;

public final class EntityTargetingUtils extends MinecraftInstance {
    public static boolean the;
    public static boolean be;
    public static boolean and;
    public static boolean of;
    public static boolean a;

    public static boolean the(EntityPlayer entityPlayer) {
        MoreChecker moreChecker;

        Class<MoreChecker> type = MoreChecker.class;

        if (!((Module)(moreChecker = (MoreChecker) LiquidBounce.moduleManager.requireModule(type))).getState()) {
            return false;
        }

        if (!((Boolean) ((Value) moreChecker.the()).get()).booleanValue()) {
            return false;
        }

        String text = entityPlayer.func_145748_c_().func_150254_d();

        if (!LiquidBounce.getMoreUsers().contains(text.replace("§r", ""))) {
            return LiquidBounce.getMoreUsers().contains(entityPlayer.func_70005_c_());
        }
        return true;
    }

    public static boolean the(IEntity iEntity, boolean flag) {
        IEntityPlayer iEntityPlayer;
        Teams teams;
        Teams teams2;
        IEntityPlayer iEntityPlayer2;

        if (!MinecraftInstance.classProvider.isEntityLivingBase(iEntity)) {
            return false;
        }
        if (!a && !iEntity.isEntityAlive()) {
            return false;
        }

        if (iEntity == null) {
            return false;
        }
        if (iEntity.equals(MinecraftInstance.mc.getThePlayer())) {
            return false;
        }
        if (!the && iEntity.isInvisible()) {
            return false;
        }
        if (!(!be || !MinecraftInstance.classProvider.isEntityPlayer(iEntity))) {
            iEntityPlayer2 = iEntity.asEntityPlayer();
            if (!flag) {
                return true;
            }
        } else {
            if (and && EntityTargetingUtils.and(iEntity)) {
                return true;
            }
            if (!of) {
                return false;
            }
            return EntityTargetingUtils.be(iEntity);
        }

        if (AntiBot.isBot(iEntityPlayer2)) {
            return false;
        }
        if (EntityTargetingUtils.the((IEntity) iEntityPlayer2)) {
            Class<NoFriends> type = NoFriends.class;

            if (!LiquidBounce.moduleManager.requireModule(type).getState()) {
                return false;
            }
        }
        if (EntityTargetingUtils.the(EntityPlayerImplKt.unwrap(iEntityPlayer2))) {
            return false;
        }
        if (iEntityPlayer2.isSpectator()) {
            return false;
        }
        Class<Teams> type2 = Teams.class;

        Teams teams3 = (Teams) LiquidBounce.moduleManager.requireModule(type2);
        while (((Module) (teams2 = teams3)).getState()
                && (teams = teams3).isInYourTeam(iEntityPlayer = iEntityPlayer2)) {
            return false;
        }
        return true;
    }

    public static boolean the(IEntity iEntity) {
        if (!MinecraftInstance.classProvider.isEntityPlayer(iEntity)) {
            return false;
        }
        if (iEntity.getName() == null) {
            return false;
        }
        FileManager must2 = LiquidBounce.it;
        String text = ColorUtils.the(iEntity.getName());

        return must2.it.containsFriendName(text);
    }

    public static boolean be(IEntity iEntity) {
        if (MinecraftInstance.classProvider.isEntityAnimal(iEntity)
                || MinecraftInstance.classProvider.isEntitySquid(iEntity)
                || MinecraftInstance.classProvider.isEntityGolem(iEntity)) return true;
        return MinecraftInstance.classProvider.isEntityBat(iEntity);
    }

    public static boolean and(IEntity iEntity) {
        if (MinecraftInstance.classProvider.isEntityMob(iEntity)
                || MinecraftInstance.classProvider.isEntityVillager(iEntity)
                || MinecraftInstance.classProvider.isEntitySlime(iEntity)) return true;
        if (MinecraftInstance.classProvider.isEntityGhast(iEntity)) return true;
        if (MinecraftInstance.classProvider.isEntityDragon(iEntity)) {
            return true;
        }
        return MinecraftInstance.classProvider.isEntityShulker(iEntity);
    }

    public static String the(INetworkPlayerInfo iNetworkPlayerInfo) {
        String text;

        if (iNetworkPlayerInfo.getDisplayName() != null) {
            return iNetworkPlayerInfo.getDisplayName().getFormattedText();
        }
        ITeam iTeam = iNetworkPlayerInfo.getPlayerTeam();

        String name = iNetworkPlayerInfo.getGameProfile().getName();
        if (iTeam == null) {
            text = name;
            return text;
        }
        text = iTeam.formatString(name);
        return text;
    }

    public static int the(IEntityPlayer iEntityPlayer) {
        if (iEntityPlayer == null) return 0;
        INetworkPlayerInfo iNetworkPlayerInfo = MinecraftInstance.mc.getNetHandler().getPlayerInfo(iEntityPlayer.getUniqueID());
        if (iNetworkPlayerInfo == null) {
            return 0;
        }

        return iNetworkPlayerInfo.getResponseTime();
    }

    static {
        the = false;
        be = true;
        and = true;
        of = false;
        a = false;
    }
}
