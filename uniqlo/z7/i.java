package z7;

import kotlin.jvm.functions.Function0;

/* compiled from: CouponDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class i extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j<Object, Object, Object> f38098a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Boolean f38099b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j<Object, Object, Object> jVar, Boolean bool) {
        super(0);
        this.f38098a = jVar;
        this.f38099b = bool;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return this.f38098a.d(this.f38099b, false);
    }
}
