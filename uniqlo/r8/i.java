package r8;

import com.fastretailing.data.barcodereader.entity.BarcodeHistory;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class i<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> f29234a;

    public i(n<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> nVar) {
        this.f29234a = nVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        List<? extends BarcodeHistory> it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        n<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> nVar = this.f29234a;
        nVar.u.c(nVar.f29297k.b(it));
    }
}
