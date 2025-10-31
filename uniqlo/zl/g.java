package zl;

import h1.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BindingExt.kt */
/* loaded from: classes2.dex */
public final class g extends k.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1.k f38609a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f38610b;

    public g(h1.o oVar, c cVar) {
        this.f38609a = oVar;
        this.f38610b = cVar;
    }

    @Override // h1.k.a
    public final void e(int i10, @NotNull h1.k sender) {
        String str;
        boolean z10;
        Intrinsics.checkNotNullParameter(sender, "sender");
        if (sender instanceof h1.o) {
            gk.w wVar = (gk.w) lj.g.a((h1.o) sender);
            if (wVar != null) {
                c cVar = this.f38610b;
                ek.n0 n0Var = (ek.n0) lj.g.a(cVar.f38766j1);
                String str2 = null;
                if (n0Var != null) {
                    str = n0Var.f13140f;
                } else {
                    str = null;
                }
                if (str != null && str.length() != 0) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    cVar.f38531m1.R2();
                    cVar.a0(false);
                } else {
                    ek.n0 n0Var2 = (ek.n0) lj.g.a(cVar.f38766j1);
                    if (n0Var2 != null) {
                        str2 = n0Var2.f13140f;
                    }
                    cVar.f38539w1 = lj.o0.f(str2);
                    cVar.G1.c(y9.g.f36739a);
                }
                Integer num = cVar.f38749a0;
                int value = wVar.getValue();
                cVar.f38780s.getClass();
                f3.b(value, num);
                cVar.H0 = Integer.valueOf(wVar.getValue());
                return;
            }
            return;
        }
        StringBuilder o10 = a0.f.o("onPropertyChanged called with sender: ", sender.getClass().getSimpleName(), " which is not holder of listener: ");
        o10.append(this.f38609a);
        throw new IllegalStateException(o10.toString());
    }
}
