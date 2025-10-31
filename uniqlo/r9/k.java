package r9;

import com.fastretailing.data.common.entity.SPAResponseT;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentOnboardingViewModel.kt */
/* loaded from: classes.dex */
public final class k<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f29539a;

    public k(i iVar) {
        this.f29539a = iVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        boolean z10;
        SPAResponseT it = (SPAResponseT) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        tr.b<Boolean> bVar = this.f29539a.f29533s;
        k9.p pVar = (k9.p) it.getResult();
        if (pVar != null) {
            z10 = pVar.a();
        } else {
            z10 = false;
        }
        bVar.c(Boolean.valueOf(z10));
    }
}
