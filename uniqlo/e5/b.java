package e5;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.h0;
import androidx.lifecycle.k;
import androidx.lifecycle.p;
import androidx.lifecycle.r;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Iterator;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;
import w.g;

/* compiled from: FragmentStateAdapter.java */
/* loaded from: classes.dex */
public abstract class b extends RecyclerView.f<i> implements j {

    /* renamed from: d, reason: collision with root package name */
    public final k f12485d;

    /* renamed from: e, reason: collision with root package name */
    public final h0 f12486e;

    /* renamed from: i, reason: collision with root package name */
    public c f12489i;

    /* renamed from: f, reason: collision with root package name */
    public final w.e<Fragment> f12487f = new w.e<>();

    /* renamed from: g, reason: collision with root package name */
    public final w.e<Fragment.f> f12488g = new w.e<>();
    public final w.e<Integer> h = new w.e<>();

    /* renamed from: j, reason: collision with root package name */
    public boolean f12490j = false;

    /* renamed from: k, reason: collision with root package name */
    public boolean f12491k = false;

    /* compiled from: FragmentStateAdapter.java */
    /* loaded from: classes.dex */
    public class a implements p {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i f12492a;

        public a(i iVar) {
            this.f12492a = iVar;
        }

        @Override // androidx.lifecycle.p
        public final void f(@NonNull r rVar, @NonNull k.a aVar) {
            b bVar = b.this;
            if (bVar.f12486e.M()) {
                return;
            }
            rVar.getLifecycle().c(this);
            i iVar = this.f12492a;
            FrameLayout frameLayout = (FrameLayout) iVar.f5531a;
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            if (e0.g.b(frameLayout)) {
                bVar.H(iVar);
            }
        }
    }

    /* compiled from: FragmentStateAdapter.java */
    /* renamed from: e5.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0173b extends RecyclerView.h {
        public AbstractC0173b(int i10) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public abstract void a();

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void b() {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void c(Object obj, int i10, int i11) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void d(int i10, int i11) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void e(int i10, int i11) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void f(int i10, int i11) {
            a();
        }
    }

    /* compiled from: FragmentStateAdapter.java */
    /* loaded from: classes.dex */
    public class c {

        /* renamed from: a, reason: collision with root package name */
        public f f12494a;

        /* renamed from: b, reason: collision with root package name */
        public g f12495b;

        /* renamed from: c, reason: collision with root package name */
        public h f12496c;

        /* renamed from: d, reason: collision with root package name */
        public ViewPager2 f12497d;

        /* renamed from: e, reason: collision with root package name */
        public long f12498e = -1;

        public c() {
        }

        @NonNull
        public static ViewPager2 a(@NonNull RecyclerView recyclerView) {
            ViewParent parent = recyclerView.getParent();
            if (parent instanceof ViewPager2) {
                return (ViewPager2) parent;
            }
            throw new IllegalStateException("Expected ViewPager2 instance. Got: " + parent);
        }

        public final void b(boolean z10) {
            boolean z11;
            int currentItem;
            boolean z12;
            b bVar = b.this;
            if (bVar.f12486e.M() || this.f12497d.getScrollState() != 0) {
                return;
            }
            w.e<Fragment> eVar = bVar.f12487f;
            if (eVar.j() == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11 || bVar.m() == 0 || (currentItem = this.f12497d.getCurrentItem()) >= bVar.m()) {
                return;
            }
            long j10 = currentItem;
            if (j10 == this.f12498e && !z10) {
                return;
            }
            Fragment fragment = null;
            Fragment fragment2 = (Fragment) eVar.e(j10, null);
            if (fragment2 != null && fragment2.D()) {
                this.f12498e = j10;
                h0 h0Var = bVar.f12486e;
                androidx.fragment.app.a e10 = a0.a.e(h0Var, h0Var);
                for (int i10 = 0; i10 < eVar.j(); i10++) {
                    long f10 = eVar.f(i10);
                    Fragment k10 = eVar.k(i10);
                    if (k10.D()) {
                        if (f10 != this.f12498e) {
                            e10.o(k10, k.b.STARTED);
                        } else {
                            fragment = k10;
                        }
                        if (f10 == this.f12498e) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        k10.m0(z12);
                    }
                }
                if (fragment != null) {
                    e10.o(fragment, k.b.RESUMED);
                }
                if (!e10.f3555a.isEmpty()) {
                    e10.j();
                }
            }
        }
    }

    public b(@NonNull h0 h0Var, @NonNull k kVar) {
        this.f12486e = h0Var;
        this.f12485d = kVar;
        B();
    }

    public static void C(@NonNull View view, @NonNull FrameLayout frameLayout) {
        if (frameLayout.getChildCount() <= 1) {
            if (view.getParent() == frameLayout) {
                return;
            }
            if (frameLayout.getChildCount() > 0) {
                frameLayout.removeAllViews();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            frameLayout.addView(view);
            return;
        }
        throw new IllegalStateException("Design assumption violated.");
    }

    public final boolean D(long j10) {
        if (j10 >= 0 && j10 < m()) {
            return true;
        }
        return false;
    }

    @NonNull
    public abstract Fragment E(int i10);

    public final void F() {
        w.e<Fragment> eVar;
        w.e<Integer> eVar2;
        boolean z10;
        Fragment fragment;
        View view;
        if (this.f12491k && !this.f12486e.M()) {
            w.d dVar = new w.d();
            int i10 = 0;
            while (true) {
                eVar = this.f12487f;
                int j10 = eVar.j();
                eVar2 = this.h;
                if (i10 >= j10) {
                    break;
                }
                long f10 = eVar.f(i10);
                if (!D(f10)) {
                    dVar.add(Long.valueOf(f10));
                    eVar2.i(f10);
                }
                i10++;
            }
            if (!this.f12490j) {
                this.f12491k = false;
                for (int i11 = 0; i11 < eVar.j(); i11++) {
                    long f11 = eVar.f(i11);
                    if (eVar2.f33675a) {
                        eVar2.d();
                    }
                    boolean z11 = true;
                    if (a7.g.C(eVar2.f33676b, eVar2.f33678d, f11) >= 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10 && ((fragment = (Fragment) eVar.e(f11, null)) == null || (view = fragment.O) == null || view.getParent() == null)) {
                        z11 = false;
                    }
                    if (!z11) {
                        dVar.add(Long.valueOf(f11));
                    }
                }
            }
            Iterator it = dVar.iterator();
            while (true) {
                g.a aVar = (g.a) it;
                if (aVar.hasNext()) {
                    I(((Long) aVar.next()).longValue());
                } else {
                    return;
                }
            }
        }
    }

    public final Long G(int i10) {
        Long l10 = null;
        int i11 = 0;
        while (true) {
            w.e<Integer> eVar = this.h;
            if (i11 < eVar.j()) {
                if (eVar.k(i11).intValue() == i10) {
                    if (l10 == null) {
                        l10 = Long.valueOf(eVar.f(i11));
                    } else {
                        throw new IllegalStateException("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                    }
                }
                i11++;
            } else {
                return l10;
            }
        }
    }

    public final void H(@NonNull i iVar) {
        Fragment fragment = (Fragment) this.f12487f.e(iVar.f5535e, null);
        if (fragment != null) {
            FrameLayout frameLayout = (FrameLayout) iVar.f5531a;
            View view = fragment.O;
            if (!fragment.D() && view != null) {
                throw new IllegalStateException("Design assumption violated.");
            }
            boolean D = fragment.D();
            h0 h0Var = this.f12486e;
            if (D && view == null) {
                h0Var.U(new e5.c(this, fragment, frameLayout), false);
                return;
            }
            if (fragment.D() && view.getParent() != null) {
                if (view.getParent() != frameLayout) {
                    C(view, frameLayout);
                    return;
                }
                return;
            }
            if (fragment.D()) {
                C(view, frameLayout);
                return;
            }
            if (!h0Var.M()) {
                h0Var.U(new e5.c(this, fragment, frameLayout), false);
                h0Var.getClass();
                androidx.fragment.app.a aVar = new androidx.fragment.app.a(h0Var);
                aVar.d(0, fragment, "f" + iVar.f5535e, 1);
                aVar.o(fragment, k.b.STARTED);
                aVar.j();
                this.f12489i.b(false);
                return;
            }
            if (h0Var.H) {
                return;
            }
            this.f12485d.a(new a(iVar));
            return;
        }
        throw new IllegalStateException("Design assumption violated.");
    }

    public final void I(long j10) {
        ViewParent parent;
        w.e<Fragment> eVar = this.f12487f;
        Fragment fragment = (Fragment) eVar.e(j10, null);
        if (fragment == null) {
            return;
        }
        View view = fragment.O;
        if (view != null && (parent = view.getParent()) != null) {
            ((FrameLayout) parent).removeAllViews();
        }
        boolean D = D(j10);
        w.e<Fragment.f> eVar2 = this.f12488g;
        if (!D) {
            eVar2.i(j10);
        }
        if (!fragment.D()) {
            eVar.i(j10);
            return;
        }
        h0 h0Var = this.f12486e;
        if (h0Var.M()) {
            this.f12491k = true;
            return;
        }
        if (fragment.D() && D(j10)) {
            eVar2.g(j10, h0Var.Z(fragment));
        }
        h0Var.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(h0Var);
        aVar.n(fragment);
        aVar.j();
        eVar.i(j10);
    }

    @Override // e5.j
    @NonNull
    public final Bundle a() {
        w.e<Fragment> eVar = this.f12487f;
        int j10 = eVar.j();
        w.e<Fragment.f> eVar2 = this.f12488g;
        Bundle bundle = new Bundle(eVar2.j() + j10);
        for (int i10 = 0; i10 < eVar.j(); i10++) {
            long f10 = eVar.f(i10);
            Fragment fragment = (Fragment) eVar.e(f10, null);
            if (fragment != null && fragment.D()) {
                this.f12486e.T(bundle, fragment, a0.f.g("f#", f10));
            }
        }
        for (int i11 = 0; i11 < eVar2.j(); i11++) {
            long f11 = eVar2.f(i11);
            if (D(f11)) {
                bundle.putParcelable(a0.f.g("s#", f11), (Parcelable) eVar2.e(f11, null));
            }
        }
        return bundle;
    }

    @Override // e5.j
    public final void d(@NonNull Parcelable parcelable) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        w.e<Fragment.f> eVar = this.f12488g;
        boolean z14 = false;
        if (eVar.j() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            w.e<Fragment> eVar2 = this.f12487f;
            if (eVar2.j() == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                Bundle bundle = (Bundle) parcelable;
                if (bundle.getClassLoader() == null) {
                    bundle.setClassLoader(getClass().getClassLoader());
                }
                for (String str : bundle.keySet()) {
                    if (str.startsWith("f#") && str.length() > 2) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        eVar2.g(Long.parseLong(str.substring(2)), this.f12486e.B(bundle, str));
                    } else {
                        if (str.startsWith("s#") && str.length() > 2) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (z13) {
                            long parseLong = Long.parseLong(str.substring(2));
                            Fragment.f fVar = (Fragment.f) bundle.getParcelable(str);
                            if (D(parseLong)) {
                                eVar.g(parseLong, fVar);
                            }
                        } else {
                            throw new IllegalArgumentException("Unexpected key in savedState: ".concat(str));
                        }
                    }
                }
                if (eVar2.j() == 0) {
                    z14 = true;
                }
                if (!z14) {
                    this.f12491k = true;
                    this.f12490j = true;
                    F();
                    Handler handler = new Handler(Looper.getMainLooper());
                    d dVar = new d(this);
                    this.f12485d.a(new e(handler, dVar));
                    handler.postDelayed(dVar, 10000L);
                    return;
                }
                return;
            }
        }
        throw new IllegalStateException("Expected the adapter to be 'fresh' while restoring state.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final long n(int i10) {
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void r(@NonNull RecyclerView recyclerView) {
        boolean z10;
        if (this.f12489i == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            c cVar = new c();
            this.f12489i = cVar;
            cVar.f12497d = c.a(recyclerView);
            f fVar = new f(cVar);
            cVar.f12494a = fVar;
            cVar.f12497d.a(fVar);
            g gVar = new g(cVar);
            cVar.f12495b = gVar;
            A(gVar);
            h hVar = new h(cVar);
            cVar.f12496c = hVar;
            this.f12485d.a(hVar);
            return;
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void s(@NonNull i iVar, int i10) {
        boolean z10;
        Bundle bundle;
        i iVar2 = iVar;
        long j10 = iVar2.f5535e;
        FrameLayout frameLayout = (FrameLayout) iVar2.f5531a;
        int id2 = frameLayout.getId();
        Long G = G(id2);
        w.e<Integer> eVar = this.h;
        if (G != null && G.longValue() != j10) {
            I(G.longValue());
            eVar.i(G.longValue());
        }
        eVar.g(j10, Integer.valueOf(id2));
        long j11 = i10;
        w.e<Fragment> eVar2 = this.f12487f;
        if (eVar2.f33675a) {
            eVar2.d();
        }
        if (a7.g.C(eVar2.f33676b, eVar2.f33678d, j11) >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            Fragment E = E(i10);
            Bundle bundle2 = null;
            Fragment.f fVar = (Fragment.f) this.f12488g.e(j11, null);
            if (E.A == null) {
                if (fVar != null && (bundle = fVar.f3330a) != null) {
                    bundle2 = bundle;
                }
                E.f3294b = bundle2;
                eVar2.g(j11, E);
            } else {
                throw new IllegalStateException("Fragment already added");
            }
        }
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        if (e0.g.b(frameLayout)) {
            if (frameLayout.getParent() == null) {
                frameLayout.addOnLayoutChangeListener(new e5.a(this, frameLayout, iVar2));
            } else {
                throw new IllegalStateException("Design assumption violated.");
            }
        }
        F();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    @NonNull
    public final RecyclerView.d0 u(@NonNull RecyclerView recyclerView, int i10) {
        int i11 = i.u;
        FrameLayout frameLayout = new FrameLayout(recyclerView.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        frameLayout.setId(e0.e.a());
        frameLayout.setSaveEnabled(false);
        return new i(frameLayout);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void v(@NonNull RecyclerView recyclerView) {
        c cVar = this.f12489i;
        cVar.getClass();
        c.a(recyclerView).e(cVar.f12494a);
        g gVar = cVar.f12495b;
        b bVar = b.this;
        bVar.f5550a.unregisterObserver(gVar);
        bVar.f12485d.c(cVar.f12496c);
        cVar.f12497d = null;
        this.f12489i = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final /* bridge */ /* synthetic */ boolean w(@NonNull i iVar) {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void x(@NonNull i iVar) {
        H(iVar);
        F();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void z(@NonNull i iVar) {
        Long G = G(((FrameLayout) iVar.f5531a).getId());
        if (G != null) {
            I(G.longValue());
            this.h.i(G.longValue());
        }
    }
}
