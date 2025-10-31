package n8;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.order.entity.OrderStatusResult;
import kotlin.jvm.functions.Function0;
import ms.j;
import w7.s;
import wq.p;

/* compiled from: OrderStatusDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class d extends j implements Function0<p<SPAResponseT<OrderStatusResult>>> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f<Object> f24285a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f24286b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f24287c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f<Object> fVar, int i10, int i11) {
        super(0);
        this.f24285a = fVar;
        this.f24286b = i10;
        this.f24287c = i11;
    }

    @Override // kotlin.jvm.functions.Function0
    public final p<SPAResponseT<OrderStatusResult>> invoke() {
        f<Object> fVar = this.f24285a;
        h hVar = fVar.f24289a;
        int i10 = this.f24286b;
        int i11 = this.f24287c;
        return s.b(hVar.a(i10, i11), fVar.f24291c, false, new d(fVar, i10, i11));
    }
}
