package z7;

import com.fastretailing.data.coupon.entity.CouponEnvironment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CouponDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class d<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j<Object, Object, Object> f38086a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f38087b;

    public d(j<Object, Object, Object> jVar, boolean z10) {
        this.f38086a = jVar;
        this.f38087b = z10;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        wq.b b9;
        String memberCouponId = (String) obj;
        Intrinsics.checkNotNullParameter(memberCouponId, "memberCouponId");
        j<Object, Object, Object> jVar = this.f38086a;
        b9 = jVar.f38100a.b(memberCouponId, CouponEnvironment.STORE, null, null, null, null, null, null);
        u uVar = jVar.f38101b;
        uVar.getClass();
        Intrinsics.checkNotNullParameter(memberCouponId, "memberCouponId");
        dr.h hVar = new dr.h(new t(0, uVar, memberCouponId));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        dr.a c10 = b9.c(hVar);
        Intrinsics.checkNotNullExpressionValue(c10, "andThen(...)");
        c cVar = new c(jVar);
        return w7.s.a(c10, jVar.f38105f, this.f38087b, cVar).l();
    }
}
