package no;

import ek.n0;
import h1.k;
import h1.o;
import ij.ks;
import kotlin.jvm.internal.Intrinsics;
import no.f;
import org.jetbrains.annotations.NotNull;

/* compiled from: BindingExt.kt */
/* loaded from: classes2.dex */
public final class e extends k.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f24602a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ks f24603b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f.a f24604c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f24605d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zl.c f24606e;

    public e(o oVar, ks ksVar, f.a aVar, n0 n0Var, zl.c cVar) {
        this.f24602a = oVar;
        this.f24603b = ksVar;
        this.f24604c = aVar;
        this.f24605d = n0Var;
        this.f24606e = cVar;
    }

    @Override // h1.k.a
    public final void e(int i10, @NotNull k sender) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        if (sender instanceof o) {
            this.f24604c.getClass();
            this.f24603b.p0(f.a.r(this.f24605d, this.f24606e));
            return;
        }
        StringBuilder o10 = a0.f.o("onPropertyChanged called with sender: ", sender.getClass().getSimpleName(), " which is not holder of listener: ");
        o10.append(this.f24602a);
        throw new IllegalStateException(o10.toString());
    }
}
