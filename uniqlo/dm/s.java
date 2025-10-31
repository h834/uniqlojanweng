package dm;

import com.fastretailing.data.common.entity.SPAResponseT;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SearchContentsViewModel.kt */
/* loaded from: classes2.dex */
public final class s<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f12092a;

    public s(q qVar) {
        this.f12092a = qVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        Boolean bool;
        ArrayList<com.fastretailing.data.product.entity.local.d> a10;
        SPAResponseT it = (SPAResponseT) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        com.fastretailing.data.product.entity.local.o oVar = (com.fastretailing.data.product.entity.local.o) it.getResult();
        if (oVar != null && (a10 = oVar.a()) != null) {
            bool = Boolean.valueOf(!a10.isEmpty());
        } else {
            bool = null;
        }
        Intrinsics.c(bool);
        boolean booleanValue = bool.booleanValue();
        q qVar = this.f12092a;
        if (booleanValue) {
            qVar.E.s(true);
            qVar.F.s(false);
        } else {
            qVar.F.s(false);
            qVar.E.s(false);
        }
    }
}
