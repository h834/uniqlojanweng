package androidx.lifecycle;

import androidx.lifecycle.k;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws.r1;

/* compiled from: Lifecycle.kt */
/* loaded from: classes.dex */
public final class n extends l implements p {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final k f3741a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final CoroutineContext f3742b;

    public n(@NotNull k lifecycle, @NotNull CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.f3741a = lifecycle;
        this.f3742b = coroutineContext;
        if (lifecycle.b() == k.b.DESTROYED) {
            r1.b(coroutineContext, null);
        }
    }

    @Override // androidx.lifecycle.p
    public final void f(@NotNull r source, @NotNull k.a event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        k kVar = this.f3741a;
        if (kVar.b().compareTo(k.b.DESTROYED) <= 0) {
            kVar.c(this);
            r1.b(this.f3742b, null);
        }
    }

    @Override // ws.g0
    @NotNull
    public final CoroutineContext i() {
        return this.f3742b;
    }
}
