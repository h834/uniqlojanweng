package nj;

import an.i1;
import dr.r;
import dr.s;
import hr.f0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.w;

/* compiled from: NotificationUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class o extends gk.a implements h {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final k8.a<ll.b> f24458g;

    @NotNull
    public final w h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final a8.f f24459i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(@NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull k8.a<ll.b> messageDataManager, @NotNull w commonPreferencesDataManager, @NotNull a8.f devicesDataManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(messageDataManager, "messageDataManager");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        this.f24458g = messageDataManager;
        this.h = commonPreferencesDataManager;
        this.f24459i = devicesDataManager;
    }

    @Override // nj.h
    @NotNull
    public final f0 A3(@NotNull String id2, @NotNull String transitionUrl) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(transitionUrl, "transitionUrl");
        f0 f0Var = new f0(this.h.J().r(this.f14801b).x(this.f14800a), new j(id2, this, transitionUrl));
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // nj.h
    @NotNull
    public final s L0(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        s o10 = this.h.j0(token).k(this.f14801b).o(this.f14800a);
        Intrinsics.checkNotNullExpressionValue(o10, "subscribeOn(...)");
        return o10;
    }

    @Override // nj.h
    @NotNull
    public final r M2(@NotNull String token, boolean z10) {
        Intrinsics.checkNotNullParameter(token, "token");
        r rVar = new r(new ir.i(this.f24459i.v(false).g(sr.a.f31338d).k(this.f14800a), new m(this, token)).c(new dr.c(new yq.l() { // from class: nj.i
            @Override // yq.l
            public final Object get() {
                o this$0 = o.this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return this$0.h.J0();
            }
        })), new n(z10, this, token));
        Intrinsics.checkNotNullExpressionValue(rVar, "onErrorResumeNext(...)");
        return rVar;
    }

    @Override // nj.h
    @NotNull
    public final wq.j<String> W3() {
        return this.f24458g.I0();
    }

    @Override // nj.h
    public final void r1(String str) {
        vt.a.f33658a.a(a0.a.k("notifyPayCompletion : ", str), new Object[0]);
        if (str == null) {
            str = "";
        }
        this.f24458g.H0(str);
    }
}
