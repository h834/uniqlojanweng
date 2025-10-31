package nm;

import h1.k;
import h1.n;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rj.a;

/* compiled from: BindingExt.kt */
/* loaded from: classes2.dex */
public final class f extends k.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f24522a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f24523b;

    public f(a.b bVar, j jVar) {
        this.f24522a = bVar;
        this.f24523b = jVar;
    }

    @Override // h1.k.a
    public final void e(int i10, @NotNull k sender) {
        boolean z10;
        Intrinsics.checkNotNullParameter(sender, "sender");
        if (sender instanceof a.b) {
            a.b bVar = (a.b) sender;
            j jVar = this.f24523b;
            n nVar = jVar.f24531t;
            if (lj.g.b(bVar) && lj.g.a(jVar.f24530s) == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            nVar.s(z10);
            Intrinsics.checkNotNullParameter(bVar, "<this>");
            if (bVar.f15069b) {
                jVar.u.s(false);
                return;
            }
            return;
        }
        StringBuilder o10 = a0.f.o("onPropertyChanged called with sender: ", sender.getClass().getSimpleName(), " which is not holder of listener: ");
        o10.append(this.f24522a);
        throw new IllegalStateException(o10.toString());
    }
}
