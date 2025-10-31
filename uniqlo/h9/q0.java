package h9;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentDataManager.kt */
/* loaded from: classes.dex */
public final class q0<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public static final q0<T> f15725a = new q0<>();

    @Override // yq.e
    public final void accept(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        vt.a.f33658a.b(androidx.activity.b.e("PaymentDataManager::ERROR :: registerNotification :", it), new Object[0]);
    }
}
