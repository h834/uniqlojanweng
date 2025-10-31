package r8;

import com.fastretailing.data.barcodereader.entity.BarcodeHistory;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class z<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> f29481a;

    public z(t<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> tVar) {
        this.f29481a = tVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        List<? extends BarcodeHistory> it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        t<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> tVar = this.f29481a;
        tVar.D.c(tVar.f29412o.b(it));
    }
}
