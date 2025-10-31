package z7;

import com.fastretailing.data.coupon.entity.CouponEnvironment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CouponDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class m<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s<Object, Object, Object> f38109a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f38110b;

    public m(s<Object, Object, Object> sVar, boolean z10) {
        this.f38109a = sVar;
        this.f38110b = z10;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        wq.b b9;
        String memberCouponId = (String) obj;
        Intrinsics.checkNotNullParameter(memberCouponId, "memberCouponId");
        s<Object, Object, Object> sVar = this.f38109a;
        b9 = sVar.f38123a.b(memberCouponId, CouponEnvironment.STORE, null, null, null, null, null, null);
        u uVar = sVar.f38124b;
        uVar.getClass();
        Intrinsics.checkNotNullParameter(memberCouponId, "memberCouponId");
        dr.h hVar = new dr.h(new t(0, uVar, memberCouponId));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        dr.a c10 = b9.c(hVar);
        Intrinsics.checkNotNullExpressionValue(c10, "andThen(...)");
        l lVar = new l(sVar);
        return w7.s.a(c10, sVar.f38128f, this.f38110b, lVar).l();
    }
}
