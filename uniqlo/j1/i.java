package j1;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SingleProcessDataStore.kt */
/* loaded from: classes.dex */
public final class i<T> extends a0<T> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Throwable f17568a;

    public i(@NotNull Throwable finalException) {
        Intrinsics.checkNotNullParameter(finalException, "finalException");
        this.f17568a = finalException;
    }
}
