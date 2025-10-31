package k1;

import androidx.datastore.core.CorruptionException;
import org.jetbrains.annotations.NotNull;

/* compiled from: NoOpCorruptionHandler.kt */
/* loaded from: classes.dex */
public final class a<T> implements j1.a<T> {
    @Override // j1.a
    public final Object a(@NotNull CorruptionException corruptionException) {
        throw corruptionException;
    }
}
