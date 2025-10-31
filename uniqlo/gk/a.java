package gk;

import an.i1;
import ar.a;
import gk.o;
import java.net.SocketTimeoutException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaseUseCase.kt */
/* loaded from: classes2.dex */
public abstract class a implements d0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final wq.o f14800a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final wq.o f14801b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final i1 f14802c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final tr.a<Boolean> f14803d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final tr.b<o> f14804e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final xq.a f14805f;

    /* compiled from: BaseUseCase.kt */
    /* renamed from: gk.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public /* synthetic */ class C0200a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14806a;

        static {
            int[] iArr = new int[o.a.values().length];
            try {
                iArr[o.a.OFFLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f14806a = iArr;
        }
    }

    public a(@NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler, @NotNull i1 networkStateObserver) {
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        this.f14800a = subscribeOnScheduler;
        this.f14801b = observeOnScheduler;
        this.f14802c = networkStateObserver;
        tr.a<Boolean> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f14803d = D;
        this.f14804e = androidx.activity.b.l("create(...)");
        this.f14805f = new xq.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void G5(a aVar, wq.b bVar, Function0 function0, int i10) {
        o.c cVar;
        if ((i10 & 1) != 0) {
            cVar = o.c.UNDEFINED;
        } else {
            cVar = null;
        }
        if ((i10 & 2) != 0) {
            function0 = null;
        }
        aVar.F5(bVar, cVar, function0);
    }

    public final void C5(@NotNull o failure) {
        Intrinsics.checkNotNullParameter(failure, "failure");
        if (failure.f14842a instanceof SocketTimeoutException) {
            te.c.a().c(failure.f14842a);
        }
        this.f14804e.c(failure);
    }

    public final void D5() {
        this.f14803d.c(Boolean.TRUE);
    }

    public final void E5() {
        this.f14803d.c(Boolean.FALSE);
    }

    public final void F5(@NotNull wq.b bVar, @NotNull o.c resolutionType, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        Intrinsics.checkNotNullParameter(resolutionType, "resolutionType");
        o.a aVar = o.a.DEFAULT;
        dr.s o10 = bVar.k(this.f14801b).o(this.f14800a);
        b bVar2 = new b(this);
        a.i iVar = ar.a.f6229d;
        a.h hVar = ar.a.f6228c;
        dr.p l10 = o10.h(bVar2, iVar, hVar, hVar).g(new c(this, aVar, function0, resolutionType)).l();
        cr.f fVar = new cr.f(new o7.b(this, 7));
        l10.b(fVar);
        Intrinsics.checkNotNullExpressionValue(fVar, "subscribe(...)");
        or.a.a(fVar, this.f14805f);
    }

    public final void H5(@NotNull Function0 call, boolean z10) {
        Intrinsics.checkNotNullParameter(call, "call");
        wq.b bVar = (wq.b) call.invoke();
        d dVar = new d(this, call);
        dr.s o10 = bVar.k(this.f14801b).o(this.f14800a);
        Intrinsics.checkNotNullExpressionValue(o10, "subscribeOn(...)");
        or.a.a(or.c.j(o10, new e(z10, this, dVar), null, 2), this.f14805f);
    }

    @Override // gk.d0
    @NotNull
    public final hr.a0 J4() {
        tr.b<o> bVar = this.f14804e;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // gk.d0
    public void dispose() {
        this.f14805f.d();
    }

    @Override // gk.d0
    @NotNull
    public final hr.a0 j4() {
        tr.a<Boolean> aVar = this.f14803d;
        return a2.p.g(aVar, aVar, "hide(...)");
    }
}
