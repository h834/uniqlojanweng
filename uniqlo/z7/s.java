package z7;

import com.fastretailing.data.coupon.entity.CouponEnvironment;
import com.fastretailing.data.coupon.entity.CouponItem;
import com.fastretailing.data.coupon.entity.CouponItemSpa;
import com.fastretailing.data.coupon.entity.CouponOrder;
import com.fastretailing.data.coupon.entity.CouponSortBy;
import com.fastretailing.data.coupon.entity.CouponUnreads;
import hr.a0;
import hr.f0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class s<COUPON_LIST, UNREAD_COUPON, COUPON> implements a<COUPON_LIST, UNREAD_COUPON, COUPON> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final v f38123a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final u f38124b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.x<COUPON_LIST, List<CouponItem>> f38125c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final w7.x<UNREAD_COUPON, CouponUnreads> f38126d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final w7.x<COUPON, CouponItemSpa> f38127e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final a8.f f38128f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final tr.a<UNREAD_COUPON> f38129g;

    @NotNull
    public final tr.a<Boolean> h;

    public s(@NotNull x remote, @NotNull u couponLocal, @NotNull w7.x couponListMapper, @NotNull w7.x couponUnreadsMapper, @NotNull w7.x couponMapper, @NotNull a8.f devicesDataManager) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(couponLocal, "couponLocal");
        Intrinsics.checkNotNullParameter(couponListMapper, "couponListMapper");
        Intrinsics.checkNotNullParameter(couponUnreadsMapper, "couponUnreadsMapper");
        Intrinsics.checkNotNullParameter(couponMapper, "couponMapper");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        this.f38123a = remote;
        this.f38124b = couponLocal;
        this.f38125c = couponListMapper;
        this.f38126d = couponUnreadsMapper;
        this.f38127e = couponMapper;
        this.f38128f = devicesDataManager;
        tr.a<UNREAD_COUPON> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f38129g = D;
        Intrinsics.checkNotNullExpressionValue(tr.a.D(), "create(...)");
        tr.a<Boolean> D2 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D2, "create(...)");
        this.h = D2;
    }

    @Override // z7.a
    @NotNull
    public final a0 a() {
        tr.a<Boolean> aVar = this.h;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // z7.a
    @NotNull
    public final a0 b() {
        tr.a<UNREAD_COUPON> aVar = this.f38129g;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // z7.a
    @NotNull
    public final f0 c() {
        f0 f0Var = new f0(this.f38124b.b(), new n(this));
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // z7.a
    @NotNull
    public final dr.r d(Boolean bool, boolean z10) {
        wq.p<CouponUnreads> a10 = this.f38123a.a(bool);
        q qVar = new q(this);
        a10.getClass();
        return w7.s.a(ag.x.d(new ir.f(a10, qVar), "ignoreElement(...)"), this.f38128f, z10, new r(this, bool));
    }

    @Override // z7.a
    @NotNull
    public final hr.v e(boolean z10) {
        u uVar = this.f38124b;
        uVar.getClass();
        ir.k kVar = new ir.k(new q5.g(uVar, 1));
        Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
        hr.v vVar = new hr.v(new ir.j(kVar, k.f38107a), new m(this, z10));
        Intrinsics.checkNotNullExpressionValue(vVar, "flatMapCompletable(...)");
        return vVar;
    }

    @Override // z7.a
    @NotNull
    public final dr.r f(List list, CouponOrder couponOrder, CouponSortBy couponSortBy, List list2, Boolean bool, Boolean bool2, boolean z10) {
        ir.h c10 = this.f38123a.c(zr.p.e(CouponEnvironment.EC, CouponEnvironment.STORE), couponOrder, couponSortBy, bool, bool2);
        o oVar = new o(this);
        c10.getClass();
        return w7.s.a(ag.x.d(new ir.f(c10, oVar), "ignoreElement(...)"), this.f38128f, z10, new p(this, list, couponOrder, couponSortBy, list2, bool, bool2));
    }

    @Override // z7.a
    @NotNull
    public final dr.h p0(@NotNull String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        dr.h hVar = new dr.h(new l7.c(2, this, id2));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // z7.a
    @NotNull
    public final dr.a z0(@NotNull ArrayList memberCouponIds) {
        Intrinsics.checkNotNullParameter(memberCouponIds, "memberCouponIds");
        u uVar = this.f38124b;
        uVar.getClass();
        Intrinsics.checkNotNullParameter(memberCouponIds, "memberCouponIds");
        dr.h hVar = new dr.h(new l7.r(2, uVar, memberCouponIds));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        dr.a c10 = hVar.c(e(true));
        Intrinsics.checkNotNullExpressionValue(c10, "andThen(...)");
        return c10;
    }
}
