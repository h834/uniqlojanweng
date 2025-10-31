package tl;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreModeViewModel.kt */
/* loaded from: classes2.dex */
public final class o<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f31758a;

    public o(j jVar) {
        this.f31758a = jVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        j jVar = this.f31758a;
        h9.q qVar = jVar.u;
        qVar.f15694d = false;
        if (booleanValue) {
            jVar.N.c(y9.g.f36739a);
            return;
        }
        xq.b m4 = qVar.F(false).m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, jVar.f29715i);
    }
}
