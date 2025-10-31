package androidx.lifecycle;

import androidx.lifecycle.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SavedStateHandleController.kt */
/* loaded from: classes.dex */
public final class g0 implements p {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f3715a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final e0 f3716b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f3717c;

    public g0(@NotNull String key, @NotNull e0 handle) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(handle, "handle");
        this.f3715a = key;
        this.f3716b = handle;
    }

    public final void a(@NotNull k lifecycle, @NotNull q4.c registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        if (!this.f3717c) {
            this.f3717c = true;
            lifecycle.a(this);
            registry.c(this.f3715a, this.f3716b.f3713e);
            return;
        }
        throw new IllegalStateException("Already attached to lifecycleOwner".toString());
    }

    @Override // androidx.lifecycle.p
    public final void f(@NotNull r source, @NotNull k.a event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == k.a.ON_DESTROY) {
            this.f3717c = false;
            source.getLifecycle().c(this);
        }
    }
}
