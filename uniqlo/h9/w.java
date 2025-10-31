package h9;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentDataManager.kt */
/* loaded from: classes.dex */
public final class w<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f15740a;

    public w(q qVar) {
        this.f15740a = qVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        k9.h banks = (k9.h) obj;
        Intrinsics.checkNotNullParameter(banks, "banks");
        vt.a.f33658a.a("PaymentDataManager::SUCCESS::fetchBanks", new Object[0]);
        k9.g a10 = banks.a();
        if (a10 == null) {
            a10 = new k9.g();
        }
        this.f15740a.f15706q.c(a10);
    }
}
