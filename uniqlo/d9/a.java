package d9;

import h1.v;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DefaultBindingItem.kt */
/* loaded from: classes.dex */
public final class a<T extends v> extends hp.a<T> {

    /* renamed from: d, reason: collision with root package name */
    public final int f11798d;

    /* renamed from: e, reason: collision with root package name */
    public final int f11799e;

    public a(int i10, int i11) {
        this.f11798d = i10;
        this.f11799e = i11;
    }

    @Override // gp.i
    public final int e() {
        return this.f11798d;
    }

    @Override // gp.i
    public final int q(int i10) {
        return i10 / this.f11799e;
    }

    @Override // hp.a
    public final void w(@NotNull T binding, int i10) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        binding.H();
    }
}
