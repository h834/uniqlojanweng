package rk;

import androidx.lifecycle.k;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import jj.jq;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt.a;

/* compiled from: FlexibleUpdateViewModel.kt */
/* loaded from: classes2.dex */
public final class i extends androidx.lifecycle.p0 implements pd.a, androidx.lifecycle.q, OnSuccessListener<nd.a> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final nd.b f29764d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final e f29765e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final zm.d f29766f;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final tr.b<sk.r> f29767i;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final tr.b<Boolean> f29768p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final tr.b<Boolean> f29769q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final xq.a f29770r;

    public i(@NotNull nd.b appUpdateManager, @NotNull e flexibleUpdateUseCase, @NotNull zm.d startupUseCase) {
        Intrinsics.checkNotNullParameter(appUpdateManager, "appUpdateManager");
        Intrinsics.checkNotNullParameter(flexibleUpdateUseCase, "flexibleUpdateUseCase");
        Intrinsics.checkNotNullParameter(startupUseCase, "startupUseCase");
        this.f29764d = appUpdateManager;
        this.f29765e = flexibleUpdateUseCase;
        this.f29766f = startupUseCase;
        this.f29767i = androidx.activity.b.l("create(...)");
        this.f29768p = androidx.activity.b.l("create(...)");
        this.f29769q = androidx.activity.b.l("create(...)");
        this.f29770r = new xq.a();
    }

    @androidx.lifecycle.z(k.a.ON_RESUME)
    public final void checkFlexibleUpdate() {
        Task<nd.a> d5 = this.f29764d.d();
        Intrinsics.checkNotNullExpressionValue(d5, "getAppUpdateInfo(...)");
        d5.addOnSuccessListener(this);
        d5.addOnFailureListener(new a2.b(20));
    }

    @Override // rd.a
    public final void d(pd.b state) {
        Intrinsics.checkNotNullParameter(state, "state");
        vt.a.f33658a.a(ag.x.f("state: ", state.c()), new Object[0]);
        int c10 = state.c();
        if (c10 != 2) {
            if (c10 == 11) {
                this.f29768p.c(Boolean.TRUE);
                return;
            }
            return;
        }
        this.f29769q.c(Boolean.TRUE);
    }

    @androidx.lifecycle.z(k.a.ON_CREATE)
    public final void onCreate() {
        this.f29764d.e(this);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(nd.a aVar) {
        nd.a aVar2 = aVar;
        if (aVar2 != null) {
            a.C0488a c0488a = vt.a.f33658a;
            boolean z10 = false;
            c0488a.a("appUpdateInfo " + aVar2, new Object[0]);
            Integer num = aVar2.f24360c;
            if (num != null) {
                int intValue = num.intValue();
                int i10 = aVar2.f24358a;
                if (i10 != 2) {
                    if (i10 == 3) {
                        StringBuilder sb2 = new StringBuilder("installStatus: ");
                        int i11 = aVar2.f24359b;
                        sb2.append(i11);
                        c0488a.a(sb2.toString(), new Object[0]);
                        if (i11 == 11) {
                            this.f29768p.c(Boolean.TRUE);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (aVar2.a(nd.c.c()) != null) {
                    z10 = true;
                }
                if (z10) {
                    ir.r s12 = this.f29765e.u4(intValue);
                    ir.r s22 = this.f29766f.t4();
                    Intrinsics.checkNotNullParameter(s12, "s1");
                    Intrinsics.checkNotNullParameter(s22, "s2");
                    wq.p m4 = wq.p.m(s12, s22, jq.f18884b);
                    Intrinsics.checkNotNullExpressionValue(m4, "Single.zip(s1, s2, BiFun…n { t, u -> Pair(t, u) })");
                    or.a.a(or.c.d(m4, or.c.f26909b, new h(this, aVar2)), this.f29770r);
                }
            }
        }
    }

    @Override // androidx.lifecycle.p0
    public final void r() {
        this.f29764d.b(this);
    }
}
