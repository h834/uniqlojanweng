package ak;

import an.i1;
import hr.f0;
import hr.s;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.w;
import wq.o;

/* compiled from: CategoryUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class c extends gk.a implements a {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final s7.a<w, hl.h, bk.a, hl.a, hl.d> f1147g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull o subscribeOnScheduler, @NotNull o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull s7.a<w, hl.h, bk.a, hl.a, hl.d> cmsDataManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(cmsDataManager, "cmsDataManager");
        this.f1147g = cmsDataManager;
    }

    @Override // ak.a
    @NotNull
    public final f0 q0(@NotNull String gender) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        s7.a<w, hl.h, bk.a, hl.a, hl.d> aVar = this.f1147g;
        gk.a.G5(this, aVar.D0(gender), null, 3);
        wq.j<Pair<String, bk.a>> q02 = aVar.q0(gender);
        b bVar = new b(gender);
        q02.getClass();
        f0 f0Var = new f0(new s(q02, bVar), ac.g.f449a);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }
}
