package qo;

import am.e;
import h1.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BindingExt.kt */
/* loaded from: classes2.dex */
public final class z1 extends k.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1.k f28795a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h1 f28796b;

    public z1(h1.o oVar, h1 h1Var) {
        this.f28795a = oVar;
        this.f28796b = h1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h1.k.a
    public final void e(int i10, @NotNull h1.k sender) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        if (sender instanceof h1.o) {
            e.c cVar = (e.c) ((h1.o) sender).f15070b;
            if (cVar != null) {
                h1 h1Var = this.f28796b;
                dm.y yVar = h1Var.f28687i0;
                if (yVar != null) {
                    yVar.C.c(cVar);
                    dm.y yVar2 = h1Var.f28687i0;
                    if (yVar2 != null) {
                        yVar2.T = cVar;
                        return;
                    } else {
                        Intrinsics.k("searchFilterViewModel");
                        throw null;
                    }
                }
                Intrinsics.k("searchFilterViewModel");
                throw null;
            }
            return;
        }
        throw new IllegalStateException("onPropertyChanged called with sender: " + sender.getClass().getSimpleName() + " which is not holder of listener: " + this.f28795a);
    }
}
