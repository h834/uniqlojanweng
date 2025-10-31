package s9;

import com.fastretailing.data.common.entity.SPAResponseT;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentCardViewModel.kt */
/* loaded from: classes.dex */
public final class u<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f30628a;

    public u(k kVar) {
        this.f30628a = kVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        String str;
        boolean z10;
        SPAResponseT it = (SPAResponseT) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        k9.y yVar = (k9.y) it.getResult();
        k9.x xVar = null;
        if (yVar != null) {
            str = yVar.a();
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            tr.b<k9.x> bVar = this.f30628a.U;
            k9.y yVar2 = (k9.y) it.getResult();
            if (yVar2 != null) {
                xVar = yVar2.b();
            }
            bVar.c(xVar);
        }
    }
}
