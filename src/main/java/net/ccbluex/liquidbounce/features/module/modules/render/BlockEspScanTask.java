package net.ccbluex.liquidbounce.features.module.modules.render;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.util.WBlockPos;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.ccbluex.liquidbounce.utils.block.BlockUtils;

public final class BlockEspScanTask implements Runnable {
    final BlockESP the;
    final int be;
    final IBlock and;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void run() {
        List list = new ArrayList();

        int intValue = -this.be;

        int intValue2 = this.be;
        while (true) {

            int intValue3;
            int intValue4;
            if ((intValue < intValue2)) {
                intValue4 = this.be;
                intValue3 = -this.be + 1;
                if ((intValue4 >= intValue3)) {

                    while (true) {
                        int intValue5 = this.be;
                        for (int i = -this.be; i < intValue5; ++i) {
                            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
                            if (player == null) {
                                Intrinsics.throwNpe();
                            }
                            int intValue6 = (int) player.getPosX() + intValue;
                            int intValue7 = (int) player.getPosY() + intValue4;
                            int intValue8 = (int) player.getPosZ() + i;
                            WBlockPos blockPos = new WBlockPos(intValue6, intValue7, intValue8);

                            if (!Intrinsics.areEqual(BlockUtils.getBlock(blockPos), this.and))
                                continue;
                            list.add(blockPos);
                        }
                        if (intValue4 == intValue3) break;
                        --intValue4;
                    }
                }
            } else {

                BlockESP.the(this.the).the();
                List list2 = BlockESP.be(this.the);
                intValue2 = 0;
                intValue4 = 0;
                synchronized (list2) {
                    try {
                        intValue3 = 0;

                        BlockESP.be(this.the).clear();

                        intValue4 = BlockESP.be(this.the).addAll(list) ? 1 : 0;
                        return;
                    } catch (Throwable throwable) {
                        Throwable throwable2 = throwable;
                        throw Throwables.rethrow(throwable2);
                    }
                }
            }

            intValue++;
        }
    }

    public BlockEspScanTask(BlockESP blockESP, int intValue, IBlock iBlock) {
        this.the = blockESP;
        this.be = intValue;
        this.and = iBlock;
    }
}
