package zl;

import h1.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BindingExt.kt */
/* loaded from: classes2.dex */
public final class r extends k.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1.k f38905a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f38906b;

    public r(h1.o oVar, n nVar) {
        this.f38905a = oVar;
        this.f38906b = nVar;
    }

    @Override // h1.k.a
    public final void e(int i10, @NotNull h1.k sender) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        if (sender instanceof h1.o) {
            if (((gk.w) lj.g.a((h1.o) sender)) != null) {
                m1.z(this.f38906b, false, false, null, null, null, null, 72);
            }
        } else {
            StringBuilder o10 = a0.f.o("onPropertyChanged called with sender: ", sender.getClass().getSimpleName(), " which is not holder of listener: ");
            o10.append(this.f38905a);
            throw new IllegalStateException(o10.toString());
        }
    }
}
