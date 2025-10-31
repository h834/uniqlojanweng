package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.h0;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: FragmentLifecycleCallbacksDispatcher.java */
/* loaded from: classes.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final CopyOnWriteArrayList<a> f3395a = new CopyOnWriteArrayList<>();

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final h0 f3396b;

    /* compiled from: FragmentLifecycleCallbacksDispatcher.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public final h0.m f3397a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f3398b;

        public a(@NonNull h0.m mVar, boolean z10) {
            this.f3397a = mVar;
            this.f3398b = z10;
        }
    }

    public d0(@NonNull h0 h0Var) {
        this.f3396b = h0Var;
    }

    public final void a(@NonNull Fragment fragment, Bundle bundle, boolean z10) {
        h0 h0Var = this.f3396b;
        Fragment fragment2 = h0Var.f3438w;
        if (fragment2 != null) {
            fragment2.w().f3429m.a(fragment, bundle, true);
        }
        Iterator<a> it = this.f3395a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z10 || next.f3398b) {
                next.f3397a.a(h0Var, fragment, bundle);
            }
        }
    }

    public final void b(@NonNull Fragment fragment, boolean z10) {
        h0 h0Var = this.f3396b;
        Context context = h0Var.u.f3339b;
        Fragment fragment2 = h0Var.f3438w;
        if (fragment2 != null) {
            fragment2.w().f3429m.b(fragment, true);
        }
        Iterator<a> it = this.f3395a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z10 || next.f3398b) {
                next.f3397a.b(h0Var, fragment, context);
            }
        }
    }

    public final void c(@NonNull Fragment fragment, Bundle bundle, boolean z10) {
        h0 h0Var = this.f3396b;
        Fragment fragment2 = h0Var.f3438w;
        if (fragment2 != null) {
            fragment2.w().f3429m.c(fragment, bundle, true);
        }
        Iterator<a> it = this.f3395a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z10 || next.f3398b) {
                next.f3397a.c(h0Var, fragment, bundle);
            }
        }
    }

    public final void d(@NonNull Fragment fragment, boolean z10) {
        h0 h0Var = this.f3396b;
        Fragment fragment2 = h0Var.f3438w;
        if (fragment2 != null) {
            fragment2.w().f3429m.d(fragment, true);
        }
        Iterator<a> it = this.f3395a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z10 || next.f3398b) {
                next.f3397a.d(h0Var, fragment);
            }
        }
    }

    public final void e(@NonNull Fragment fragment, boolean z10) {
        h0 h0Var = this.f3396b;
        Fragment fragment2 = h0Var.f3438w;
        if (fragment2 != null) {
            fragment2.w().f3429m.e(fragment, true);
        }
        Iterator<a> it = this.f3395a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z10 || next.f3398b) {
                next.f3397a.e(h0Var, fragment);
            }
        }
    }

    public final void f(@NonNull Fragment fragment, boolean z10) {
        h0 h0Var = this.f3396b;
        Fragment fragment2 = h0Var.f3438w;
        if (fragment2 != null) {
            fragment2.w().f3429m.f(fragment, true);
        }
        Iterator<a> it = this.f3395a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z10 || next.f3398b) {
                next.f3397a.f(h0Var, fragment);
            }
        }
    }

    public final void g(@NonNull Fragment fragment, boolean z10) {
        h0 h0Var = this.f3396b;
        Context context = h0Var.u.f3339b;
        Fragment fragment2 = h0Var.f3438w;
        if (fragment2 != null) {
            fragment2.w().f3429m.g(fragment, true);
        }
        Iterator<a> it = this.f3395a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z10 || next.f3398b) {
                next.f3397a.g(h0Var, fragment, context);
            }
        }
    }

    public final void h(@NonNull Fragment fragment, Bundle bundle, boolean z10) {
        h0 h0Var = this.f3396b;
        Fragment fragment2 = h0Var.f3438w;
        if (fragment2 != null) {
            fragment2.w().f3429m.h(fragment, bundle, true);
        }
        Iterator<a> it = this.f3395a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z10 || next.f3398b) {
                next.f3397a.h(h0Var, fragment, bundle);
            }
        }
    }

    public final void i(@NonNull Fragment fragment, boolean z10) {
        h0 h0Var = this.f3396b;
        Fragment fragment2 = h0Var.f3438w;
        if (fragment2 != null) {
            fragment2.w().f3429m.i(fragment, true);
        }
        Iterator<a> it = this.f3395a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z10 || next.f3398b) {
                next.f3397a.i(h0Var, fragment);
            }
        }
    }

    public final void j(@NonNull Fragment fragment, @NonNull Bundle bundle, boolean z10) {
        h0 h0Var = this.f3396b;
        Fragment fragment2 = h0Var.f3438w;
        if (fragment2 != null) {
            fragment2.w().f3429m.j(fragment, bundle, true);
        }
        Iterator<a> it = this.f3395a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z10 || next.f3398b) {
                next.f3397a.j(h0Var, fragment, bundle);
            }
        }
    }

    public final void k(@NonNull Fragment fragment, boolean z10) {
        h0 h0Var = this.f3396b;
        Fragment fragment2 = h0Var.f3438w;
        if (fragment2 != null) {
            fragment2.w().f3429m.k(fragment, true);
        }
        Iterator<a> it = this.f3395a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z10 || next.f3398b) {
                next.f3397a.k(h0Var, fragment);
            }
        }
    }

    public final void l(@NonNull Fragment fragment, boolean z10) {
        h0 h0Var = this.f3396b;
        Fragment fragment2 = h0Var.f3438w;
        if (fragment2 != null) {
            fragment2.w().f3429m.l(fragment, true);
        }
        Iterator<a> it = this.f3395a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z10 || next.f3398b) {
                next.f3397a.l(h0Var, fragment);
            }
        }
    }

    public final void m(@NonNull Fragment fragment, @NonNull View view, Bundle bundle, boolean z10) {
        h0 h0Var = this.f3396b;
        Fragment fragment2 = h0Var.f3438w;
        if (fragment2 != null) {
            fragment2.w().f3429m.m(fragment, view, bundle, true);
        }
        Iterator<a> it = this.f3395a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z10 || next.f3398b) {
                next.f3397a.m(h0Var, fragment, view, bundle);
            }
        }
    }

    public final void n(@NonNull Fragment fragment, boolean z10) {
        h0 h0Var = this.f3396b;
        Fragment fragment2 = h0Var.f3438w;
        if (fragment2 != null) {
            fragment2.w().f3429m.n(fragment, true);
        }
        Iterator<a> it = this.f3395a.iterator();
        while (it.hasNext()) {
            a next = it.next();
            if (!z10 || next.f3398b) {
                next.f3397a.n(h0Var, fragment);
            }
        }
    }
}
