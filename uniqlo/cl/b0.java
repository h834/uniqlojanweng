package cl;

import an.o1;
import androidx.lifecycle.k;
import ar.a;
import hr.h0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NewWebLoginViewModel.kt */
/* loaded from: classes2.dex */
public final class b0 extends xm.m implements androidx.lifecycle.q {

    @NotNull
    public final cl.a T;

    @NotNull
    public final xm.i U;

    @NotNull
    public final vk.b V;

    @NotNull
    public final g9.h W;

    @NotNull
    public final xq.a X;

    @NotNull
    public final tr.b<o1> Y;
    public boolean Z;

    /* renamed from: a0, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f7497a0;

    /* compiled from: NewWebLoginViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class a<T> implements yq.e {
        public a() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            String it = (String) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            b0.this.H(it);
        }
    }

    /* compiled from: NewWebLoginViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class b<T> implements yq.e {
        public b() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            String locationHeaderUrl = (String) obj;
            Intrinsics.checkNotNullParameter(locationHeaderUrl, "locationHeaderUrl");
            b0.this.H(locationHeaderUrl);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(@NotNull cl.a useCase, @NotNull xm.i webBrowserUseCase, @NotNull vk.b iqUseCase, @NotNull g9.h paymentHelper) {
        super(useCase, webBrowserUseCase, iqUseCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(webBrowserUseCase, "webBrowserUseCase");
        Intrinsics.checkNotNullParameter(iqUseCase, "iqUseCase");
        Intrinsics.checkNotNullParameter(paymentHelper, "paymentHelper");
        this.T = useCase;
        this.U = webBrowserUseCase;
        this.V = iqUseCase;
        this.W = paymentHelper;
        this.X = new xq.a();
        this.Y = androidx.activity.b.l("create(...)");
        this.f7497a0 = androidx.activity.b.l("create(...)");
    }

    @androidx.lifecycle.z(k.a.ON_STOP)
    public final void clearBackgroundDisposables() {
        this.X.d();
    }

    @Override // rj.a, androidx.lifecycle.p0
    public final void r() {
        super.r();
        clearBackgroundDisposables();
    }

    @androidx.lifecycle.z(k.a.ON_START)
    public final void startObservingForForeground() {
        cl.a aVar = this.T;
        xq.b m4 = aVar.E().m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        xq.a aVar2 = this.X;
        or.a.a(m4, aVar2);
        h0 F0 = aVar.F0();
        a aVar3 = new a();
        a.m mVar = ar.a.f6230e;
        a.h hVar = ar.a.f6228c;
        xq.b v4 = F0.v(aVar3, mVar, hVar);
        Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
        or.a.a(v4, aVar2);
        xq.b v10 = aVar.C4().v(new b(), mVar, hVar);
        Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
        or.a.a(v10, this.f29715i);
    }
}
