package c8;

import com.fastretailing.data.collection.entity.BackInStock;
import kotlin.jvm.functions.Function0;

/* compiled from: FavoritesDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class a0 extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t<Object, Object> f7223a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BackInStock f7224b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(t<Object, Object> tVar, BackInStock backInStock) {
        super(0);
        this.f7223a = tVar;
        this.f7224b = backInStock;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return this.f7223a.d0(this.f7224b, false);
    }
}
