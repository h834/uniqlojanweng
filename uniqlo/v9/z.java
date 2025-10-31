package v9;

import h1.k;
import kotlin.jvm.internal.Intrinsics;
import l9.g;
import org.jetbrains.annotations.NotNull;

/* compiled from: BindingExt.kt */
/* loaded from: classes.dex */
public final class z extends k.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1.k f33260a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d0 f33261b;

    public z(h1.o oVar, d0 d0Var) {
        this.f33260a = oVar;
        this.f33261b = d0Var;
    }

    @Override // h1.k.a
    public final void e(int i10, @NotNull h1.k sender) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        if (sender instanceof h1.o) {
            d0 d0Var = this.f33261b;
            String str = d0Var.f33210v.f15070b;
            if (str == null) {
                str = "";
            }
            d0Var.B.s(!g.a.b(d0Var, str));
            if (str.length() == 4) {
                d0Var.J.c(y9.g.f36739a);
            }
            d0Var.B();
            return;
        }
        throw new IllegalStateException("onPropertyChanged called with sender: " + sender.getClass().getSimpleName() + " which is not holder of listener: " + this.f33260a);
    }
}
