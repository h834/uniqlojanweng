package n8;

import c8.q;
import com.fastretailing.data.order.entity.OrderStatusResult;
import com.fastretailing.data.order.entity.local.OrderStatusCache;
import dr.j;
import hr.a0;
import hr.f0;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.s;
import w7.x;

/* compiled from: OrderStatusDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class f<OrderStatusT> implements a<OrderStatusT> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final h f24289a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final g f24290b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final a8.f f24291c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final x<OrderStatusT, Pair<OrderStatusResult, OrderStatusCache>> f24292d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final tr.b<Pair<OrderStatusResult, OrderStatusCache>> f24293e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final tr.b<Throwable> f24294f;

    public f(@NotNull h remote, @NotNull g local, @NotNull a8.f devicesDataManager, @NotNull x<OrderStatusT, Pair<OrderStatusResult, OrderStatusCache>> mapper) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(local, "local");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        this.f24289a = remote;
        this.f24290b = local;
        this.f24291c = devicesDataManager;
        this.f24292d = mapper;
        this.f24293e = androidx.activity.b.l("create(...)");
        this.f24294f = androidx.activity.b.l("create(...)");
    }

    @Override // n8.a
    @NotNull
    public final f0 X() {
        tr.b<Pair<OrderStatusResult, OrderStatusCache>> bVar = this.f24293e;
        bVar.getClass();
        f0 f0Var = new f0(new a0(bVar), new e(this));
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // n8.a
    @NotNull
    public final a0 r0() {
        tr.b<Throwable> bVar = this.f24294f;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // n8.a
    @NotNull
    public final j s0(int i10) {
        j jVar = new j(new ir.d(new ir.f(s.b(this.f24289a.a(i10, 5), this.f24291c, true, new d(this, i10, 5)), new b(this, i10)), new c(this)));
        Intrinsics.checkNotNullExpressionValue(jVar, "ignoreElement(...)");
        return jVar;
    }

    @Override // n8.a
    @NotNull
    public final dr.h t0() {
        dr.h hVar = new dr.h(new q(this, 1));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }
}
