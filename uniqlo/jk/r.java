package jk;

import h1.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rj.a;

/* compiled from: BindingExt.kt */
/* loaded from: classes2.dex */
public final class r extends k.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1.k f20376a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f20377b;

    public r(a.b bVar, w wVar) {
        this.f20376a = bVar;
        this.f20377b = wVar;
    }

    @Override // h1.k.a
    public final void e(int i10, @NotNull h1.k sender) {
        d9.h mVar;
        Intrinsics.checkNotNullParameter(sender, "sender");
        if (sender instanceof a.b) {
            tr.b<d9.h> bVar = this.f20377b.C;
            if (!lj.g.b((a.b) sender)) {
                mVar = new d9.l();
            } else {
                mVar = new d9.m();
            }
            bVar.c(mVar);
            return;
        }
        StringBuilder o10 = a0.f.o("onPropertyChanged called with sender: ", sender.getClass().getSimpleName(), " which is not holder of listener: ");
        o10.append(this.f20376a);
        throw new IllegalStateException(o10.toString());
    }
}
