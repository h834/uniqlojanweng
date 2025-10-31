package c8;

import com.fastretailing.data.collection.entity.BackInStock;
import kotlin.jvm.functions.Function0;

/* compiled from: FavoritesDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class m extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k<Object, Object> f7251a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BackInStock f7252b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(k<Object, Object> kVar, BackInStock backInStock) {
        super(0);
        this.f7251a = kVar;
        this.f7252b = backInStock;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return this.f7251a.d0(this.f7252b, false);
    }
}
