package kotlinx.coroutines.channels;

import java.util.NoSuchElementException;
import kotlin.Metadata;

/* compiled from: Channel.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ClosedReceiveChannelException extends NoSuchElementException {
    public ClosedReceiveChannelException() {
        super("Channel was closed");
    }
}
