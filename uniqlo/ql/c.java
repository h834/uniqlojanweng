package ql;

import an.i1;
import dr.p;
import hr.a0;
import hr.s0;
import ir.t;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import l7.a;
import ms.j;
import org.jetbrains.annotations.NotNull;
import rl.l;
import w7.z;
import wq.o;
import zr.b0;

/* compiled from: OrderStatusUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class c extends gk.a implements ql.b {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final n8.a<rl.i> f28526g;

    @NotNull
    public final l7.a<hl.b, tj.a> h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final tr.b<Boolean> f28527i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final tr.b<List<l>> f28528j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final tr.b<Boolean> f28529k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final a f28530l;

    /* compiled from: OrderStatusUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final ArrayList f28531a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final ArrayList f28532b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        public z f28533c;
    }

    /* compiled from: OrderStatusUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class b extends j implements Function1<Throwable, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f28534a = new b();

        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            Throwable it = th2;
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f21786a;
        }
    }

    /* compiled from: OrderStatusUseCaseImpl.kt */
    /* renamed from: ql.c$c, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0389c extends j implements Function1<tj.a, Unit> {
        public C0389c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(tj.a aVar) {
            tj.a it = aVar;
            Intrinsics.checkNotNullParameter(it, "it");
            c cVar = c.this;
            cVar.f28527i.c(Boolean.valueOf(it.f31711c));
            if (it.f31711c) {
                cVar.I5(1);
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: OrderStatusUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class d extends j implements Function0<Unit> {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            c.this.p4();
            return Unit.f21786a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull n8.a<rl.i> dataManager, @NotNull l7.a<hl.b, tj.a> accountDataManager, @NotNull o subscribeOnScheduler, @NotNull o observeOnScheduler, @NotNull i1 networkStateObserver) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        Intrinsics.checkNotNullParameter(accountDataManager, "accountDataManager");
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        this.f28526g = dataManager;
        this.h = accountDataManager;
        this.f28527i = androidx.activity.b.l("create(...)");
        this.f28528j = androidx.activity.b.l("create(...)");
        this.f28529k = androidx.activity.b.l("create(...)");
        this.f28530l = new a();
    }

    @Override // ql.b
    @NotNull
    public final a0 A4() {
        tr.b<Boolean> bVar = this.f28527i;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    public final void I5(int i10) {
        xq.b m4 = this.f28526g.s0(i10).l().o(this.f14800a).k(this.f14801b).m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14805f);
    }

    @Override // ql.b
    @NotNull
    public final a0 O0() {
        tr.b<Boolean> bVar = this.f28529k;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // ql.b
    @NotNull
    public final a0 X() {
        s0 x10 = this.f28526g.X().r(this.f14801b).x(this.f14800a);
        Intrinsics.checkNotNullExpressionValue(x10, "subscribeOn(...)");
        or.a.a(or.c.h(x10, null, null, new ql.d(this), 3), this.f14805f);
        tr.b<List<l>> bVar = this.f28528j;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // ql.b
    public final void X4() {
        p l10 = a.C0288a.a(this.h, false, false, false, false, 15).k(this.f14801b).o(this.f14800a).l();
        Intrinsics.checkNotNullExpressionValue(l10, "onErrorComplete(...)");
        or.a.a(or.c.j(l10, null, new d(), 1), this.f14805f);
    }

    @Override // ql.b
    public final void e1() {
        Integer d5;
        z zVar = this.f28530l.f28533c;
        if (zVar != null && (d5 = zVar.d()) != null) {
            int intValue = d5.intValue();
            Integer c10 = zVar.c();
            if (c10 != null) {
                int intValue2 = c10.intValue();
                Integer a10 = zVar.a();
                if (a10 != null && intValue > a10.intValue() * intValue2) {
                    I5(intValue2 + 1);
                }
            }
        }
    }

    @Override // ql.b
    public final void p4() {
        a aVar = this.f28530l;
        aVar.f28531a.clear();
        aVar.f28532b.clear();
        aVar.f28533c = null;
        this.f28528j.c(b0.f39229a);
        t k10 = this.h.j().l().g(this.f14801b).k(this.f14800a);
        Intrinsics.checkNotNullExpressionValue(k10, "subscribeOn(...)");
        or.a.a(or.c.d(k10, b.f28534a, new C0389c()), this.f14805f);
    }

    @Override // ql.b
    @NotNull
    public final wq.j<Throwable> r0() {
        return this.f28526g.r0();
    }
}
