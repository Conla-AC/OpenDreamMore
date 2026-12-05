package net.ccbluex.liquidbounce.injection.backend;

import net.ccbluex.liquidbounce.api.minecraft.client.entity.IAbstractClientPlayer;
import net.minecraft.client.entity.AbstractClientPlayer;
import org.jetbrains.annotations.NotNull;

public class AbstractClientPlayerImpl<T extends AbstractClientPlayer> extends EntityPlayerImpl<T>
        implements IAbstractClientPlayer {
    public AbstractClientPlayerImpl(@NotNull T wrapped) {
        super(BackendWrapperCtorChecks.require(wrapped));
    }
}
