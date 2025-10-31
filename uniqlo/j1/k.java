package j1;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SingleProcessDataStore.kt */
/* loaded from: classes.dex */
public final class k<T> extends a0<T> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Throwable f17569a;

    public k(@NotNull Throwable readException) {
        Intrinsics.checkNotNullParameter(readException, "readException");
        this.f17569a = readException;
    }
}
