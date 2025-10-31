package qk;

import an.i1;
import hr.a0;
import hr.f0;
import hr.l0;
import hr.m0;
import ir.n;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.j;
import org.jetbrains.annotations.NotNull;
import wq.o;
import wq.p;

/* compiled from: ForceUpdateUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class b extends gk.a implements qk.a {

    /* renamed from: g, reason: collision with root package name */
    public final int f28505g;

    @NotNull
    public final a8.f h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final s8.a<zm.a> f28506i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final tr.b<String> f28507j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final tr.b<zm.a> f28508k;

    /* compiled from: ForceUpdateUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class a<T> implements yq.e {
        public a() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            zm.a it = (zm.a) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            b.this.f28508k.c(it);
        }
    }

    /* compiled from: ForceUpdateUseCaseImpl.kt */
    /* renamed from: qk.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0388b extends j implements Function1<Exception, Unit> {
        public C0388b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Exception exc) {
            Exception it = exc;
            Intrinsics.checkNotNullParameter(it, "it");
            b.this.f28508k.onError(it);
            return Unit.f21786a;
        }
    }

    /* compiled from: ForceUpdateUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class c<T> implements yq.e {
        public c() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            String it = (String) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            b.this.f28507j.c(it);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull o subscribeOnScheduler, @NotNull o observeOnScheduler, int i10, @NotNull i1 networkStateObserver, @NotNull a8.f devicesDataManager, @NotNull s8.a<zm.a> remoteConfigDataManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        Intrinsics.checkNotNullParameter(remoteConfigDataManager, "remoteConfigDataManager");
        this.f28505g = i10;
        this.h = devicesDataManager;
        this.f28506i = remoteConfigDataManager;
        this.f28507j = androidx.activity.b.l("create(...)");
        this.f28508k = androidx.activity.b.l("create(...)");
    }

    @Override // qk.a
    @NotNull
    public final a0 A5() {
        tr.b<zm.a> bVar = this.f28508k;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // qk.a
    public final void J() {
        p<String> v4 = this.h.v(false);
        c cVar = new c();
        v4.getClass();
        dr.j jVar = new dr.j(new ir.f(v4, cVar));
        Intrinsics.checkNotNullExpressionValue(jVar, "ignoreElement(...)");
        gk.a.G5(this, jVar, null, 3);
    }

    @Override // qk.a
    public final void b1() {
        s8.a<zm.a> aVar = this.f28506i;
        n x10 = aVar.x();
        a aVar2 = new a();
        x10.getClass();
        dr.j jVar = new dr.j(new ir.f(x10, aVar2));
        Intrinsics.checkNotNullExpressionValue(jVar, "ignoreElement(...)");
        gk.a.G5(this, jVar, null, 3);
        or.a.a(or.c.h(aVar.a(), null, null, new C0388b(), 3), this.f14805f);
    }

    @Override // qk.a
    @NotNull
    public final a0 p() {
        tr.b<String> bVar = this.f28507j;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // qk.a
    @NotNull
    public final f0 z4() {
        tr.b<zm.a> bVar = this.f28508k;
        bVar.getClass();
        f0 f0Var = new f0(new m0(new l0(bVar)), new qk.c(this));
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }
}
