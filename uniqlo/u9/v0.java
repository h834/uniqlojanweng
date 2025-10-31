package u9;

import h1.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BindingExt.kt */
/* loaded from: classes.dex */
public final class v0 extends k.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1.k f32452a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x0 f32453b;

    public v0(h1.o oVar, x0 x0Var) {
        this.f32452a = oVar;
        this.f32453b = x0Var;
    }

    @Override // h1.k.a
    public final void e(int i10, @NotNull h1.k sender) {
        boolean z10;
        Intrinsics.checkNotNullParameter(sender, "sender");
        if (sender instanceof h1.o) {
            x0 x0Var = this.f32453b;
            x0.x(x0Var);
            h1.n nVar = x0Var.f32460s;
            String str = x0Var.f32458q.f15070b;
            if (str != null && str.length() != 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            nVar.s(!z10);
            return;
        }
        throw new IllegalStateException("onPropertyChanged called with sender: " + sender.getClass().getSimpleName() + " which is not holder of listener: " + this.f32452a);
    }
}
