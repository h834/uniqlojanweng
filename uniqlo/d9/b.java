package d9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DefaultItem.kt */
/* loaded from: classes.dex */
public final class b extends gp.i<gp.h> {

    /* renamed from: d, reason: collision with root package name */
    public final int f11800d;

    /* renamed from: e, reason: collision with root package name */
    public final int f11801e;

    public b(int i10, int i11) {
        this.f11800d = i10;
        this.f11801e = i11;
    }

    @Override // gp.i
    public final int e() {
        return this.f11800d;
    }

    @Override // gp.i
    public final void k(@NotNull gp.h viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
    }

    @Override // gp.i
    public final int q(int i10) {
        return i10 / this.f11801e;
    }
}
