package x8;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.store.entity.StoreDetail;
import com.fastretailing.data.store.entity.StoreDetailResult;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreRemoteV2.kt */
/* loaded from: classes.dex */
public final class q<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f35209a;

    public q(p pVar) {
        this.f35209a = pVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        List list;
        SPAResponseT it = (SPAResponseT) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f35209a.getClass();
        if (it.getResult() != null) {
            list = zr.o.b(it.getResult());
        } else {
            list = null;
        }
        String status = it.getStatus();
        if (status == null) {
            status = "";
        }
        return wq.p.f(new StoreDetail(status, new StoreDetailResult(list)));
    }
}
