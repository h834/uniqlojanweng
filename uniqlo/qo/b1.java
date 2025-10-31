package qo;

import h1.k;
import ij.kx;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BindingExt.kt */
/* loaded from: classes2.dex */
public final class b1 extends k.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1.k f28639a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g1 f28640b;

    public b1(h1.n nVar, g1 g1Var) {
        this.f28639a = nVar;
        this.f28640b = g1Var;
    }

    @Override // h1.k.a
    public final void e(int i10, @NotNull h1.k sender) {
        int i11;
        Intrinsics.checkNotNullParameter(sender, "sender");
        if (sender instanceof h1.n) {
            h1.n nVar = (h1.n) sender;
            kx kxVar = this.f28640b.f28668l;
            if (kxVar != null) {
                if (nVar.f15069b) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                kxVar.I.setVisibility(i11);
                return;
            }
            Intrinsics.k("contentBinding");
            throw null;
        }
        StringBuilder o10 = a0.f.o("onPropertyChanged called with sender: ", sender.getClass().getSimpleName(), " which is not holder of listener: ");
        o10.append(this.f28639a);
        throw new IllegalStateException(o10.toString());
    }
}
