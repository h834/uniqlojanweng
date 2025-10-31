package r8;

import com.fastretailing.data.personalcheckout.entity.ScanProduct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class c0<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> f29152a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ScanProduct f29153b;

    public c0(t<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> tVar, ScanProduct scanProduct) {
        this.f29152a = tVar;
        this.f29153b = scanProduct;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        List<? extends ScanProduct> list = (List) obj;
        Intrinsics.checkNotNullParameter(list, "list");
        t<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> tVar = this.f29152a;
        tr.a<List<Object>> aVar = tVar.F;
        w7.x<Object, ScanProduct> xVar = tVar.f29413p;
        aVar.c(xVar.b(list));
        tVar.G.c(xVar.a(this.f29153b));
    }
}
