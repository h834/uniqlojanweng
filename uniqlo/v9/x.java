package v9;

import h1.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BindingExt.kt */
/* loaded from: classes.dex */
public final class x extends k.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1.k f33256a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d0 f33257b;

    public x(h1.o oVar, d0 d0Var) {
        this.f33256a = oVar;
        this.f33257b = d0Var;
    }

    @Override // h1.k.a
    public final void e(int i10, @NotNull h1.k sender) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        if (sender instanceof h1.o) {
            this.f33257b.D.c(y9.g.f36739a);
        } else {
            throw new IllegalStateException("onPropertyChanged called with sender: " + sender.getClass().getSimpleName() + " which is not holder of listener: " + this.f33256a);
        }
    }
}
