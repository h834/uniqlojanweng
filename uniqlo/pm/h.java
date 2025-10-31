package pm;

import h1.k;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BindingExt.kt */
/* loaded from: classes2.dex */
public final class h extends k.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1.k f27626a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function2 f27627b;

    public h(h1.o oVar, k kVar) {
        this.f27626a = oVar;
        this.f27627b = kVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h1.k.a
    public final void e(int i10, @NotNull h1.k sender) {
        String str;
        Intrinsics.checkNotNullParameter(sender, "sender");
        if (sender instanceof h1.o) {
            a aVar = a.COLOR;
            xl.d0 d0Var = (xl.d0) ((h1.o) sender).f15070b;
            if (d0Var != null) {
                str = d0Var.f35847d;
            } else {
                str = null;
            }
            this.f27627b.invoke(aVar, str);
            return;
        }
        StringBuilder o10 = a0.f.o("onPropertyChanged called with sender: ", sender.getClass().getSimpleName(), " which is not holder of listener: ");
        o10.append(this.f27626a);
        throw new IllegalStateException(o10.toString());
    }
}
