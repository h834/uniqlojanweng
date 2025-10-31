package h9;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentDataManager.kt */
/* loaded from: classes.dex */
public final class s<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public static final s<T> f15728a = new s<>();

    @Override // yq.e
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        vt.a.f33658a.b(androidx.activity.b.e("PaymentDataManager::ERROR :: deletePayment :", it), new Object[0]);
    }
}
