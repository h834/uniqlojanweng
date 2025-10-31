package h9;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentDataManager.kt */
/* loaded from: classes.dex */
public final class f0<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f15649a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f15650b;

    public f0(q qVar, String str) {
        this.f15649a = qVar;
        this.f15650b = str;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        k9.j it = (k9.j) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (this.f15649a.f15699j != null) {
            ir.k kVar = new ir.k(new a8.g(this.f15650b, 1));
            Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
            return kVar;
        }
        Intrinsics.k("cspHelper");
        throw null;
    }
}
