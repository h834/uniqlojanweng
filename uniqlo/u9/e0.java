package u9;

import h1.k;
import kotlin.jvm.internal.Intrinsics;
import l9.g;
import org.jetbrains.annotations.NotNull;

/* compiled from: BindingExt.kt */
/* loaded from: classes.dex */
public final class e0 extends k.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1.k f32394a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i0 f32395b;

    public e0(h1.o oVar, i0 i0Var) {
        this.f32394a = oVar;
        this.f32395b = i0Var;
    }

    @Override // h1.k.a
    public final void e(int i10, @NotNull h1.k sender) {
        z0 z0Var;
        Intrinsics.checkNotNullParameter(sender, "sender");
        if (sender instanceof h1.o) {
            i0 i0Var = this.f32395b;
            String str = i0Var.f32411x.f15070b;
            if (str == null) {
                str = "";
            }
            if (g.a.b(i0Var, str)) {
                z0Var = z0.NONE;
            } else {
                z0Var = z0.MISSING_DIGITS;
            }
            i0Var.B.s(z0Var);
            i0Var.C();
            return;
        }
        throw new IllegalStateException("onPropertyChanged called with sender: " + sender.getClass().getSimpleName() + " which is not holder of listener: " + this.f32394a);
    }
}
