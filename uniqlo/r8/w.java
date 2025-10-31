package r8;

import com.fastretailing.data.barcodereader.entity.BarcodeHistory;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class w<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> f29461a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BarcodeHistory f29462b;

    public w(t<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> tVar, BarcodeHistory barcodeHistory) {
        this.f29461a = tVar;
        this.f29462b = barcodeHistory;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        List<? extends BarcodeHistory> list = (List) obj;
        Intrinsics.checkNotNullParameter(list, "list");
        t<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> tVar = this.f29461a;
        tr.a<List<Object>> aVar = tVar.D;
        w7.x<Object, BarcodeHistory> xVar = tVar.f29412o;
        aVar.c(xVar.b(list));
        tVar.E.c(xVar.a(this.f29462b));
    }
}
