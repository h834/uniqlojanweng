package an;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.h0;
import com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt.a;

/* compiled from: LifecycleCallbacks.kt */
/* loaded from: classes2.dex */
public final class s0 extends h0.m {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f1596a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Function2<androidx.fragment.app.h0, Fragment, Unit> f1597b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final Function2<androidx.fragment.app.h0, Fragment, Unit> f1598c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final ls.n<androidx.fragment.app.h0, Fragment, Bundle, Unit> f1599d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final ls.n<androidx.fragment.app.h0, Fragment, Bundle, Unit> f1600e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final ls.o<androidx.fragment.app.h0, Fragment, View, Bundle, Unit> f1601f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final ls.n<androidx.fragment.app.h0, Fragment, Bundle, Unit> f1602g;

    @NotNull
    public final Function2<androidx.fragment.app.h0, Fragment, Unit> h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final Function2<androidx.fragment.app.h0, Fragment, Unit> f1603i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final Function2<androidx.fragment.app.h0, Fragment, Unit> f1604j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final Function2<androidx.fragment.app.h0, Fragment, Unit> f1605k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final ls.n<androidx.fragment.app.h0, Fragment, Bundle, Unit> f1606l;

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public final Function2<androidx.fragment.app.h0, Fragment, Unit> f1607m;

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    public final Function2<androidx.fragment.app.h0, Fragment, Unit> f1608n;

    /* renamed from: o, reason: collision with root package name */
    @NotNull
    public final Function2<androidx.fragment.app.h0, Fragment, Unit> f1609o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f1610p;

    public s0(jj.a aVar, jj.b bVar, Function2 function2, HomeActivity.j jVar, int i10) {
        String tag;
        Function2<androidx.fragment.app.h0, Fragment, Unit> onPreAttached;
        Function2<androidx.fragment.app.h0, Fragment, Unit> onAttached;
        l0 onPreCreated;
        m0 onCreated;
        n0 onViewCreated;
        o0 onActivityCreated;
        p0 onStarted;
        Function2 onResumed;
        r0 onPaused;
        Function2<androidx.fragment.app.h0, Fragment, Unit> onStopped;
        f0 onSaveInstanceState;
        g0 onViewDestroyed;
        h0 onDestroyed;
        i0 onDetached;
        if ((i10 & 1) != 0) {
            tag = "lifecycle";
        } else {
            tag = null;
        }
        if ((i10 & 2) != 0) {
            onPreAttached = j0.f1521a;
        } else {
            onPreAttached = aVar;
        }
        if ((i10 & 4) != 0) {
            onAttached = k0.f1570a;
        } else {
            onAttached = bVar;
        }
        if ((i10 & 8) != 0) {
            onPreCreated = l0.f1578a;
        } else {
            onPreCreated = null;
        }
        if ((i10 & 16) != 0) {
            onCreated = m0.f1584a;
        } else {
            onCreated = null;
        }
        if ((i10 & 32) != 0) {
            onViewCreated = n0.f1586a;
        } else {
            onViewCreated = null;
        }
        if ((i10 & 64) != 0) {
            onActivityCreated = o0.f1588a;
        } else {
            onActivityCreated = null;
        }
        if ((i10 & 128) != 0) {
            onStarted = p0.f1590a;
        } else {
            onStarted = null;
        }
        if ((i10 & 256) != 0) {
            onResumed = q0.f1592a;
        } else {
            onResumed = function2;
        }
        if ((i10 & 512) != 0) {
            onPaused = r0.f1594a;
        } else {
            onPaused = null;
        }
        if ((i10 & 1024) != 0) {
            onStopped = e0.f1485a;
        } else {
            onStopped = jVar;
        }
        if ((i10 & 2048) != 0) {
            onSaveInstanceState = f0.f1487a;
        } else {
            onSaveInstanceState = null;
        }
        if ((i10 & 4096) != 0) {
            onViewDestroyed = g0.f1500a;
        } else {
            onViewDestroyed = null;
        }
        if ((i10 & 8192) != 0) {
            onDestroyed = h0.f1506a;
        } else {
            onDestroyed = null;
        }
        if ((i10 & 16384) != 0) {
            onDetached = i0.f1513a;
        } else {
            onDetached = null;
        }
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(onPreAttached, "onPreAttached");
        Intrinsics.checkNotNullParameter(onAttached, "onAttached");
        Intrinsics.checkNotNullParameter(onPreCreated, "onPreCreated");
        Intrinsics.checkNotNullParameter(onCreated, "onCreated");
        Intrinsics.checkNotNullParameter(onViewCreated, "onViewCreated");
        Intrinsics.checkNotNullParameter(onActivityCreated, "onActivityCreated");
        Intrinsics.checkNotNullParameter(onStarted, "onStarted");
        Intrinsics.checkNotNullParameter(onResumed, "onResumed");
        Intrinsics.checkNotNullParameter(onPaused, "onPaused");
        Intrinsics.checkNotNullParameter(onStopped, "onStopped");
        Intrinsics.checkNotNullParameter(onSaveInstanceState, "onSaveInstanceState");
        Intrinsics.checkNotNullParameter(onViewDestroyed, "onViewDestroyed");
        Intrinsics.checkNotNullParameter(onDestroyed, "onDestroyed");
        Intrinsics.checkNotNullParameter(onDetached, "onDetached");
        this.f1596a = tag;
        this.f1597b = onPreAttached;
        this.f1598c = onAttached;
        this.f1599d = onPreCreated;
        this.f1600e = onCreated;
        this.f1601f = onViewCreated;
        this.f1602g = onActivityCreated;
        this.h = onStarted;
        this.f1603i = onResumed;
        this.f1604j = onPaused;
        this.f1605k = onStopped;
        this.f1606l = onSaveInstanceState;
        this.f1607m = onViewDestroyed;
        this.f1608n = onDestroyed;
        this.f1609o = onDetached;
        this.f1610p = true;
    }

    @Override // androidx.fragment.app.h0.m
    public final void a(@NotNull androidx.fragment.app.h0 fm2, @NotNull Fragment f10, Bundle bundle) {
        Intrinsics.checkNotNullParameter(fm2, "fm");
        Intrinsics.checkNotNullParameter(f10, "f");
        o(f10, "F/ActivityCreated");
        this.f1602g.a(fm2, f10, bundle);
    }

    @Override // androidx.fragment.app.h0.m
    public final void b(@NotNull androidx.fragment.app.h0 fm2, @NotNull Fragment f10, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(fm2, "fm");
        Intrinsics.checkNotNullParameter(f10, "f");
        Intrinsics.checkNotNullParameter(context, "context");
        o(f10, "F/Attached");
        this.f1598c.invoke(fm2, f10);
    }

    @Override // androidx.fragment.app.h0.m
    public final void c(@NotNull androidx.fragment.app.h0 fm2, @NotNull Fragment f10, Bundle bundle) {
        Intrinsics.checkNotNullParameter(fm2, "fm");
        Intrinsics.checkNotNullParameter(f10, "f");
        o(f10, "F/Created");
        this.f1600e.a(fm2, f10, bundle);
    }

    @Override // androidx.fragment.app.h0.m
    public final void d(@NotNull androidx.fragment.app.h0 fm2, @NotNull Fragment f10) {
        Intrinsics.checkNotNullParameter(fm2, "fm");
        Intrinsics.checkNotNullParameter(f10, "f");
        o(f10, "F/Destroyed");
        this.f1608n.invoke(fm2, f10);
    }

    @Override // androidx.fragment.app.h0.m
    public final void e(@NotNull androidx.fragment.app.h0 fm2, @NotNull Fragment f10) {
        Intrinsics.checkNotNullParameter(fm2, "fm");
        Intrinsics.checkNotNullParameter(f10, "f");
        o(f10, "F/Detached");
        this.f1609o.invoke(fm2, f10);
    }

    @Override // androidx.fragment.app.h0.m
    public final void f(@NotNull androidx.fragment.app.h0 fm2, @NotNull Fragment f10) {
        Intrinsics.checkNotNullParameter(fm2, "fm");
        Intrinsics.checkNotNullParameter(f10, "f");
        o(f10, "F/Paused");
        this.f1604j.invoke(fm2, f10);
    }

    @Override // androidx.fragment.app.h0.m
    public final void g(@NotNull androidx.fragment.app.h0 fm2, @NotNull Fragment f10, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(fm2, "fm");
        Intrinsics.checkNotNullParameter(f10, "f");
        Intrinsics.checkNotNullParameter(context, "context");
        o(f10, "F/PreAttached");
        this.f1597b.invoke(fm2, f10);
    }

    @Override // androidx.fragment.app.h0.m
    public final void h(@NotNull androidx.fragment.app.h0 fm2, @NotNull Fragment f10, Bundle bundle) {
        Intrinsics.checkNotNullParameter(fm2, "fm");
        Intrinsics.checkNotNullParameter(f10, "f");
        o(f10, "F/PreCreated");
        this.f1599d.a(fm2, f10, bundle);
    }

    @Override // androidx.fragment.app.h0.m
    public final void i(@NotNull androidx.fragment.app.h0 fm2, @NotNull Fragment f10) {
        Intrinsics.checkNotNullParameter(fm2, "fm");
        Intrinsics.checkNotNullParameter(f10, "f");
        o(f10, "F/Resumed");
        this.f1603i.invoke(fm2, f10);
    }

    @Override // androidx.fragment.app.h0.m
    public final void j(@NotNull androidx.fragment.app.h0 fm2, @NotNull Fragment f10, @NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(fm2, "fm");
        Intrinsics.checkNotNullParameter(f10, "f");
        Intrinsics.checkNotNullParameter(outState, "outState");
        o(f10, "F/SaveInstanceState");
        this.f1606l.a(fm2, f10, outState);
    }

    @Override // androidx.fragment.app.h0.m
    public final void k(@NotNull androidx.fragment.app.h0 fm2, @NotNull Fragment f10) {
        Intrinsics.checkNotNullParameter(fm2, "fm");
        Intrinsics.checkNotNullParameter(f10, "f");
        o(f10, "F/Started");
        this.h.invoke(fm2, f10);
    }

    @Override // androidx.fragment.app.h0.m
    public final void l(@NotNull androidx.fragment.app.h0 fm2, @NotNull Fragment f10) {
        Intrinsics.checkNotNullParameter(fm2, "fm");
        Intrinsics.checkNotNullParameter(f10, "f");
        o(f10, "F/Stopped");
        this.f1605k.invoke(fm2, f10);
    }

    @Override // androidx.fragment.app.h0.m
    public final void m(@NotNull androidx.fragment.app.h0 fm2, @NotNull Fragment f10, @NotNull View v4, Bundle bundle) {
        Intrinsics.checkNotNullParameter(fm2, "fm");
        Intrinsics.checkNotNullParameter(f10, "f");
        Intrinsics.checkNotNullParameter(v4, "v");
        o(f10, "F/ViewCreated");
        this.f1601f.j(fm2, f10, v4, bundle);
    }

    @Override // androidx.fragment.app.h0.m
    public final void n(@NotNull androidx.fragment.app.h0 fm2, @NotNull Fragment f10) {
        Intrinsics.checkNotNullParameter(fm2, "fm");
        Intrinsics.checkNotNullParameter(f10, "f");
        o(f10, "F/ViewDestroyed");
        this.f1607m.invoke(fm2, f10);
    }

    public final void o(Fragment fragment, String str) {
        if (this.f1610p) {
            a.C0488a c0488a = vt.a.f33658a;
            c0488a.j(this.f1596a);
            c0488a.f(str + ": " + fragment, new Object[0]);
        }
    }
}
