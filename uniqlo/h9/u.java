package h9;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentDataManager.kt */
/* loaded from: classes.dex */
public final class u<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f15737a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f15738b;

    public u(q qVar, String str) {
        this.f15737a = qVar;
        this.f15738b = str;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        k9.j it = (k9.j) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        g9.g gVar = this.f15737a.f15699j;
        if (gVar != null) {
            String bankCode = this.f15738b;
            Intrinsics.checkNotNullParameter(bankCode, "bankCode");
            ir.k kVar = new ir.k(new g9.c(0, bankCode, gVar));
            Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
            return kVar;
        }
        Intrinsics.k("cspHelper");
        throw null;
    }
}
