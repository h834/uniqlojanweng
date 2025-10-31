package rk;

import an.e1;
import an.o1;
import android.view.View;
import android.widget.CheckBox;
import com.uniqlo.ja.catalogue.view.mobile.home.c;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BottomNavigationViewModel.kt */
/* loaded from: classes2.dex */
public final class d extends androidx.lifecycle.p0 {
    public q8.v A;

    @NotNull
    public final tr.b<Integer> B;

    @NotNull
    public final tr.a<Integer> C;
    public int D;

    @NotNull
    public final tr.b<Pair<HashMap<c.a, Boolean>, String>> E;

    @NotNull
    public final tr.b<o1> F;

    @NotNull
    public final xq.a G;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final l f29740d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final wq.o f29741e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final wq.o f29742f;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final tr.b<Integer> f29743i;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final tr.a<Integer> f29744p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final tr.b<Boolean> f29745q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final h1.n f29746r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final h1.o<e1> f29747s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final tr.b<e1> f29748t;

    @NotNull
    public final tr.b<e1> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f29749v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f29750w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f29751x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f29752y;

    /* renamed from: z, reason: collision with root package name */
    public int f29753z;

    public d(@NotNull an.a0 featureFlagsConfiguration, @NotNull l homeUseCase, @NotNull wq.o observeOnScheduler, @NotNull wq.o subscribeOnScheduler) {
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(homeUseCase, "homeUseCase");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        this.f29740d = homeUseCase;
        this.f29741e = observeOnScheduler;
        this.f29742f = subscribeOnScheduler;
        this.f29743i = androidx.activity.b.l("create(...)");
        tr.a<Integer> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f29744p = D;
        this.f29745q = androidx.activity.b.l("create(...)");
        this.f29746r = new h1.n(false);
        this.f29747s = new h1.o<>(e1.Default);
        this.f29748t = androidx.activity.b.l("create(...)");
        this.u = androidx.activity.b.l("create(...)");
        this.f29749v = androidx.activity.b.l("create(...)");
        this.f29750w = androidx.activity.b.l("create(...)");
        this.f29751x = androidx.activity.b.l("create(...)");
        this.f29752y = androidx.activity.b.l("create(...)");
        Intrinsics.checkNotNullExpressionValue(new tr.b(), "create(...)");
        Intrinsics.checkNotNullExpressionValue(new tr.b(), "create(...)");
        tr.b<Integer> bVar = new tr.b<>();
        Intrinsics.checkNotNullExpressionValue(bVar, "create(...)");
        this.B = bVar;
        tr.a<Integer> D2 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D2, "create(...)");
        this.C = D2;
        this.E = androidx.activity.b.l("create(...)");
        this.F = androidx.activity.b.l("create(...)");
        this.G = new xq.a();
    }

    @Override // androidx.lifecycle.p0
    public final void r() {
        this.G.d();
        this.f29740d.dispose();
    }

    public final void s() {
        this.F.c(o1.f1589a);
    }

    public final void t(int i10) {
        this.f29744p.c(Integer.valueOf(i10));
    }

    public final void u(@NotNull e1 tab, View view) {
        CheckBox checkBox;
        Intrinsics.checkNotNullParameter(tab, "tab");
        s();
        h1.o<e1> oVar = this.f29747s;
        if (oVar.f15070b == tab) {
            this.f29748t.c(tab);
        } else {
            this.u.c(tab);
        }
        oVar.s(tab);
        if (view instanceof CheckBox) {
            checkBox = (CheckBox) view;
        } else {
            checkBox = null;
        }
        if (checkBox != null) {
            checkBox.setChecked(true);
        }
    }
}
