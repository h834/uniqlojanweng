package yl;

import an.o1;
import androidx.lifecycle.p0;
import h1.l;
import h1.n;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductImageViewModel.kt */
/* loaded from: classes2.dex */
public final class a extends p0 {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final l f37604d = new l();

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final n f37605e = new n(false);

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final n f37606f = new n(true);

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final n f37607i = new n(true);

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f37608p = androidx.activity.b.l("create(...)");

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final tr.b<Boolean> f37609q = androidx.activity.b.l("create(...)");

    public final void s(boolean z10) {
        int size = this.f37604d.size();
        n nVar = this.f37605e;
        if (size < 2) {
            nVar.s(false);
        } else {
            nVar.s(z10);
        }
        this.f37606f.s(z10);
    }
}
