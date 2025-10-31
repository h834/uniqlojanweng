package qo;

import h1.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BindingExt.kt */
/* loaded from: classes2.dex */
public final class a1 extends k.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1.k f28633a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g1 f28634b;

    public a1(h1.n nVar, g1 g1Var) {
        this.f28633a = nVar;
        this.f28634b = g1Var;
    }

    @Override // h1.k.a
    public final void e(int i10, @NotNull h1.k sender) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        if (sender instanceof h1.n) {
            this.f28634b.A(((h1.n) sender).f15069b);
        } else {
            StringBuilder o10 = a0.f.o("onPropertyChanged called with sender: ", sender.getClass().getSimpleName(), " which is not holder of listener: ");
            o10.append(this.f28633a);
            throw new IllegalStateException(o10.toString());
        }
    }
}
