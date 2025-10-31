package fo;

import androidx.recyclerview.widget.RecyclerView;
import h1.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BindingExt.kt */
/* loaded from: classes2.dex */
public final class l1 extends k.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1.k f14150a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f14151b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k1 f14152c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wl.i1 f14153d;

    public l1(h1.q qVar, RecyclerView recyclerView, k1 k1Var, wl.i1 i1Var) {
        this.f14150a = qVar;
        this.f14151b = recyclerView;
        this.f14152c = k1Var;
        this.f14153d = i1Var;
    }

    @Override // h1.k.a
    public final void e(int i10, @NotNull h1.k sender) {
        Intrinsics.checkNotNullParameter(sender, "sender");
        if (sender instanceof h1.q) {
            this.f14151b.post(new n1(this.f14152c, this.f14153d));
        } else {
            StringBuilder o10 = a0.f.o("onPropertyChanged called with sender: ", sender.getClass().getSimpleName(), " which is not holder of listener: ");
            o10.append(this.f14150a);
            throw new IllegalStateException(o10.toString());
        }
    }
}
