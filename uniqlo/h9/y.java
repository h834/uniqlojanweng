package h9;

import com.fastretailing.data.common.ApiException;
import com.fastretailing.data.common.SpaException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentDataManager.kt */
/* loaded from: classes.dex */
public final class y<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f15742a;

    public y(q qVar) {
        this.f15742a = qVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Integer num;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        vt.a.f33658a.g(androidx.activity.b.e("PaymentDataManager::ERROR :: fetchPaymentAccounts :", it), new Object[0]);
        if (it instanceof ApiException) {
            num = Integer.valueOf(((ApiException) it).f7977a);
        } else if (it instanceof SpaException) {
            num = ((SpaException) it).f7982a;
        } else {
            num = 0;
        }
        q qVar = this.f15742a;
        if (num == null || num.intValue() != 401) {
            qVar.f15705p.c(it);
        }
        if (num == null || num.intValue() != 404 || !qVar.s()) {
            qVar.f15704o.c(new k9.c(null, null, null));
        }
    }
}
