package r9;

import com.fastretailing.data.common.ApiException;
import com.fastretailing.data.common.SpaException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentOnboardingViewModel.kt */
/* loaded from: classes.dex */
public final class l<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f29544a;

    public l(i iVar) {
        this.f29544a = iVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Integer num;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof ApiException) {
            num = Integer.valueOf(((ApiException) it).f7977a);
        } else if (it instanceof SpaException) {
            num = ((SpaException) it).f7982a;
        } else {
            num = 0;
        }
        i iVar = this.f29544a;
        if (num != null && num.intValue() == 401) {
            iVar.f29533s.c(Boolean.FALSE);
        } else {
            iVar.getClass();
            iVar.s(new y9.b(g9.b.w(it), 13));
        }
    }
}
