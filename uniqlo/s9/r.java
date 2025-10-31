package s9;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentCardViewModel.kt */
/* loaded from: classes.dex */
public final class r<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f30625a;

    public r(k kVar) {
        this.f30625a = kVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Boolean bool = (Boolean) obj;
        k kVar = this.f30625a;
        h1.n nVar = kVar.E;
        if (nVar != null) {
            if (nVar.f15069b && !bool.booleanValue()) {
                h9.q qVar = kVar.f30606p;
                xq.b m4 = qVar.A(false).m();
                Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
                xq.a aVar = kVar.f14664d;
                or.a.a(m4, aVar);
                xq.b m7 = qVar.y(n9.j.UNREGISTERED).m();
                Intrinsics.checkNotNullExpressionValue(m7, "subscribe(...)");
                or.a.a(m7, aVar);
                xq.b m10 = qVar.w("", true).m();
                Intrinsics.checkNotNullExpressionValue(m10, "subscribe(...)");
                or.a.a(m10, aVar);
            } else if (!nVar.f15069b) {
                Intrinsics.c(bool);
                if (bool.booleanValue()) {
                    kVar.z();
                }
            }
        }
        h1.n nVar2 = kVar.E;
        if (nVar2 == null) {
            Intrinsics.c(bool);
            kVar.E = new h1.n(bool.booleanValue());
        } else {
            Intrinsics.c(bool);
            nVar2.s(bool.booleanValue());
        }
    }
}
