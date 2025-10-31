package u9;

import h1.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BindingExt.kt */
/* loaded from: classes.dex */
public final class d0 extends k.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1.k f32374a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i0 f32375b;

    public d0(h1.o oVar, i0 i0Var) {
        this.f32374a = oVar;
        this.f32375b = i0Var;
    }

    @Override // h1.k.a
    public final void e(int i10, @NotNull h1.k sender) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        if (sender instanceof h1.o) {
            this.f32375b.C();
        } else {
            throw new IllegalStateException("onPropertyChanged called with sender: " + sender.getClass().getSimpleName() + " which is not holder of listener: " + this.f32374a);
        }
    }
}
