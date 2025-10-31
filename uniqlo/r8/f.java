package r8;

import com.fastretailing.data.barcodereader.entity.BarcodeHistory;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class f<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> f29182a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BarcodeHistory f29183b;

    public f(n<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> nVar, BarcodeHistory barcodeHistory) {
        this.f29182a = nVar;
        this.f29183b = barcodeHistory;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        List<? extends BarcodeHistory> list = (List) obj;
        Intrinsics.checkNotNullParameter(list, "list");
        n<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> nVar = this.f29182a;
        tr.a<List<Object>> aVar = nVar.u;
        w7.x<Object, BarcodeHistory> xVar = nVar.f29297k;
        aVar.c(xVar.b(list));
        nVar.f29307v.c(xVar.a(this.f29183b));
    }
}
