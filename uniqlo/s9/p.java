package s9;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentCardViewModel.kt */
/* loaded from: classes.dex */
public final class p<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f30623a;

    public p(k kVar) {
        this.f30623a = kVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        vt.a.f33658a.a("openSmsauth isDeviceIdChanged : " + booleanValue, new Object[0]);
        k kVar = this.f30623a;
        h9.q qVar = kVar.f30606p;
        qVar.f15694d = false;
        if (booleanValue) {
            kVar.J.c(y9.g.f36739a);
            return;
        }
        xq.b m4 = qVar.F(false).m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, kVar.f14664d);
    }
}
