package net.ccbluex.liquidbounce.features.command.commands;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.IExtractedFunctions;
import net.ccbluex.liquidbounce.api.minecraft.client.block.IBlock;
import net.ccbluex.liquidbounce.features.command.Command;
import net.ccbluex.liquidbounce.features.module.modules.render.XRay;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import org.jetbrains.annotations.NotNull;

public final class XRayBlockListCommand extends Command {
    final XRay the;

    public XRayBlockListCommand(XRay xRay, String commandName, String[] aliases) {
        super(commandName, aliases);
        this.the = xRay;
    }

    @Override
    public void execute(@NotNull String[] strings) {
        byte index = 2;
        Intrinsics.checkParameterIsNotNull(strings, "");
        if (strings.length > 1) {
            if (StringsKt__StringsJVMKt.equals(strings[1], "add", true)) {
                if (strings.length > index) {
                    try {
                        IBlock block;
                        try {
                            block = the().getBlockById(Integer.parseInt(strings[index]));
                        } catch (NumberFormatException numberFormatException) {
                            IBlock block2 = the().getBlockFromName(strings[index]);
                            if (block2 == null || the().getIdFromBlock(block2) <= 0) {
                                StringBuilder textBuilder = new StringBuilder();

                                textBuilder = textBuilder.append("§7Block §8");

                                textBuilder = textBuilder.append(strings[index]);

                                this.chat(textBuilder.append("§7 does not exist!").toString());
                                return;
                            }

                            block = block2;
                        }

                        if (block != null && !this.the.getXrayBlocks().contains(block)) {
                            this.the.getXrayBlocks().add(block);

                            LiquidBounce.INSTANCE.to().be(LiquidBounce.INSTANCE.to().I);
                            StringBuilder textBuilder2 = new StringBuilder();

                            textBuilder2 = textBuilder2.append("§7Added block §8");

                            textBuilder2 = textBuilder2.append(block.getLocalizedName());

                            this.chat(textBuilder2.append("§7.").toString());
                            this.playEdit();
                            return;
                        }

                        this.chat("This block is already on the list.");
                        return;
                    } catch (NumberFormatException numberFormatException2) {
                        this.chatSyntaxError();
                        return;
                    }
                }

                this.chatSyntax("xray add <block_id>");
                return;
            }

            if (StringsKt__StringsJVMKt.equals(strings[1], "remove", true)) {
                if (strings.length > index) {
                    try {
                        IBlock block3;
                        try {
                            block3 = the().getBlockById(Integer.parseInt(strings[index]));
                        } catch (NumberFormatException numberFormatException3) {
                            IBlock block4 = the().getBlockFromName(strings[index]);
                            if (block4 == null || the().getIdFromBlock(block4) <= 0) {
                                StringBuilder textBuilder3 = new StringBuilder();

                                textBuilder3 = textBuilder3.append("§7Block §8");

                                textBuilder3 = textBuilder3.append(strings[index]);

                                this.chat(textBuilder3.append("§7 does not exist!").toString());
                                return;
                            }

                            block3 = block4;
                        }

                        if (block3 != null && this.the.getXrayBlocks().contains(block3)) {
                            this.the.getXrayBlocks().remove(block3);

                            LiquidBounce.INSTANCE.to().be(LiquidBounce.INSTANCE.to().I);
                            StringBuilder textBuilder4 = new StringBuilder();

                            textBuilder4 = textBuilder4.append("§7Removed block §8");

                            textBuilder4 = textBuilder4.append(block3.getLocalizedName());

                            this.chat(textBuilder4.append("§7.").toString());
                            this.playEdit();
                            return;
                        }

                        this.chat("This block is not on the list.");
                        return;
                    } catch (NumberFormatException numberFormatException4) {
                        this.chatSyntaxError();
                        return;
                    }
                }

                this.chatSyntax("xray remove <block_id>");
                return;
            }

            if (StringsKt__StringsJVMKt.equals(strings[1], "list", true)) {
                this.chat("§8Xray blocks:");

                Iterable xrayBlocks = this.the.getXrayBlocks();

                for (Object value : xrayBlocks) {
                    IBlock block5 = (IBlock) value;

                    StringBuilder textBuilder5 = new StringBuilder();

                    textBuilder5 = textBuilder5.append("§8");

                    textBuilder5 = textBuilder5.append(block5.getLocalizedName());

                    textBuilder5 = textBuilder5.append(" §7-§c ");

                    this.chat(textBuilder5.append(the().getIdFromBlock(block5)).toString());
                }

                return;
            }
        }

        this.chatSyntax("xray <add, remove, list>");
    }

    public static final IExtractedFunctions the() {
        return MinecraftInstance.functions;
    }
}
