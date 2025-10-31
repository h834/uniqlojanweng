package z7;

import kotlin.jvm.functions.Function0;

/* compiled from: CouponDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class r extends ms.j implements Function0<wq.b> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s<Object, Object, Object> f38121a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Boolean f38122b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s<Object, Object, Object> sVar, Boolean bool) {
        super(0);
        this.f38121a = sVar;
        this.f38122b = bool;
    }

    @Override // kotlin.jvm.functions.Function0
    public final wq.b invoke() {
        return this.f38121a.d(this.f38122b, false);
    }
}
