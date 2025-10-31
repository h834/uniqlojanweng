package androidx.lifecycle;

import androidx.lifecycle.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SavedStateHandleSupport.kt */
/* loaded from: classes.dex */
public final class f0 implements p {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final j0 f3714a;

    public f0(@NotNull j0 provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.f3714a = provider;
    }

    @Override // androidx.lifecycle.p
    public final void f(@NotNull r source, @NotNull k.a event) {
        boolean z10;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == k.a.ON_CREATE) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            source.getLifecycle().c(this);
            this.f3714a.b();
        } else {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + event).toString());
        }
    }
}
