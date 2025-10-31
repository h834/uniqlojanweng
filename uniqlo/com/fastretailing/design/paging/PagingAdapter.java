package com.fastretailing.design.paging;

import android.content.Context;
import android.os.IBinder;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.v;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import d9.c;
import d9.d;
import d9.f;
import d9.g;
import d9.j;
import d9.k;
import d9.m;
import d9.n;
import d9.p;
import d9.q;
import gp.e;
import gp.h;
import gp.i;
import gp.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tr.b;
import zr.b0;
import zr.o;
import zr.z;

/* compiled from: PagingAdapter.kt */
/* loaded from: classes.dex */
public class PagingAdapter<T> extends e<h> implements q {

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final g<T> f8176j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f8177k;

    /* renamed from: l, reason: collision with root package name */
    public final int f8178l;

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public final b<c> f8179m;

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    public final l f8180n;

    /* renamed from: o, reason: collision with root package name */
    @NotNull
    public final l f8181o;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final l f8182p;

    /* renamed from: q, reason: collision with root package name */
    public d9.h f8183q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public List<? extends i<?>> f8184r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public List<? extends i<?>> f8185s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8186t;
    public int u;

    /* renamed from: v, reason: collision with root package name */
    public int f8187v;

    /* compiled from: PagingAdapter.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class ScrollControlLayoutManager extends GridLayoutManager {
        public boolean U;

        public ScrollControlLayoutManager(int i10) {
            super(i10);
            this.U = true;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
        public final boolean o() {
            if (super.o() && this.U) {
                return true;
            }
            return false;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
        public final boolean p() {
            if (super.p() && this.U) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: PagingAdapter.kt */
    /* loaded from: classes.dex */
    public static final class a extends RecyclerView.s {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ScrollControlLayoutManager f8188a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<T> f8189b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(ScrollControlLayoutManager scrollControlLayoutManager, PagingAdapter<? super T> pagingAdapter) {
            this.f8188a = scrollControlLayoutManager;
            this.f8189b = pagingAdapter;
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0050  */
        /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
        @Override // androidx.recyclerview.widget.RecyclerView.s
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void b(@NotNull RecyclerView recyclerView, int i10, int i11) {
            boolean z10;
            v vVar;
            View currentFocus;
            IBinder windowToken;
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            if (i11 <= 0) {
                return;
            }
            int a12 = this.f8188a.a1();
            PagingAdapter<T> pagingAdapter = this.f8189b;
            boolean z11 = true;
            if (pagingAdapter.f8177k) {
                int i12 = pagingAdapter.u;
                if (a12 > i12 - 4) {
                    pagingAdapter.u = i12 + pagingAdapter.f8178l;
                    z10 = true;
                    if (a12 < pagingAdapter.m() - 4 && !z10) {
                        z11 = false;
                    }
                    if (!pagingAdapter.f8186t && z11) {
                        return;
                    }
                    pagingAdapter.f8186t = z11;
                    if (z11) {
                        d9.h hVar = pagingAdapter.f8183q;
                        if (!(hVar instanceof m) && !(hVar instanceof k)) {
                            pagingAdapter.f8179m.c(c.f11802a);
                        }
                    }
                    if (i11 <= 10) {
                        Context context = recyclerView.getContext();
                        if (context instanceof v) {
                            vVar = (v) context;
                        } else {
                            vVar = null;
                        }
                        if (vVar != null && (currentFocus = vVar.getCurrentFocus()) != null && (windowToken = currentFocus.getWindowToken()) != null) {
                            Object systemService = context.getSystemService("input_method");
                            Intrinsics.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                            ((InputMethodManager) systemService).hideSoftInputFromWindow(windowToken, 0);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            z10 = false;
            if (a12 < pagingAdapter.m() - 4) {
                z11 = false;
            }
            if (!pagingAdapter.f8186t) {
            }
            pagingAdapter.f8186t = z11;
            if (z11) {
            }
            if (i11 <= 10) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PagingAdapter(@NotNull g<? super T> pagingItemFactory, boolean z10, int i10) {
        Intrinsics.checkNotNullParameter(pagingItemFactory, "pagingItemFactory");
        this.f8176j = pagingItemFactory;
        this.f8177k = z10;
        this.f8178l = i10;
        this.f8179m = androidx.activity.b.l("create(...)");
        l lVar = new l();
        this.f8180n = lVar;
        l lVar2 = new l();
        this.f8181o = lVar2;
        l lVar3 = new l();
        this.f8182p = lVar3;
        b0 b0Var = b0.f39229a;
        this.f8184r = b0Var;
        this.f8185s = b0Var;
        this.f8187v = pagingItemFactory.d();
        this.f14957f = 24;
        D(lVar);
        D(lVar2);
        D(lVar3);
    }

    public static void O(PagingAdapter pagingAdapter, l lVar, boolean z10, boolean z11, boolean z12, int i10) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        if ((i10 & 4) != 0) {
            z12 = false;
        }
        pagingAdapter.getClass();
        d dVar = new d(lVar);
        if (z10) {
            dVar.invoke();
        }
        d9.e eVar = new d9.e(lVar);
        if (z11) {
            eVar.invoke();
        }
        f fVar = new f(lVar);
        if (z12) {
            fVar.invoke();
        }
    }

    public boolean M() {
        return this.f8184r.isEmpty();
    }

    public final void N(@NotNull d9.h status, boolean z10) {
        Intrinsics.checkNotNullParameter(status, "status");
        boolean z11 = status instanceof d9.l;
        if (z11 && (this.f8183q instanceof k)) {
            return;
        }
        this.f8183q = status;
        boolean z12 = status instanceof m;
        l lVar = this.f8181o;
        l lVar2 = this.f8180n;
        g<T> gVar = this.f8176j;
        if (z12) {
            O(this, lVar2, true, false, false, 6);
            O(this, lVar, true, false, false, 6);
            if (this.f8184r.isEmpty()) {
                R();
                O(this, lVar2, false, true, false, 5);
                return;
            } else {
                O(this, lVar2, false, false, true, 3);
                if (this.f8184r.size() > 4) {
                    lVar2.B(gVar.e());
                    return;
                }
                return;
            }
        }
        boolean z13 = status instanceof n;
        l lVar3 = this.f8182p;
        if (z13) {
            O(this, lVar2, true, true, false, 4);
            O(this, lVar, true, true, false, 4);
            lVar2.z(this.f8184r);
            b0 b0Var = b0.f39229a;
            this.f8184r = b0Var;
            lVar3.z(this.f8185s);
            this.f8185s = b0Var;
            R();
            return;
        }
        if (z11) {
            O(this, lVar2, false, true, true, 1);
            return;
        }
        if (status instanceof d9.i) {
            boolean z14 = ((d9.i) status).f11806a;
            new d(lVar2).invoke();
            new d9.e(lVar2).invoke();
            new f(lVar2).invoke();
            O(this, lVar, true, true, false, 4);
            lVar2.D(this.f8184r, z14);
            i<?> b9 = gVar.b();
            if (b9 != null) {
                List<? extends i<?>> b10 = o.b(b9);
                this.f8185s = b10;
                lVar3.D(b10, z14);
                return;
            }
            return;
        }
        if (status instanceof j) {
            Q();
            return;
        }
        if (status instanceof k) {
            if (!z10) {
                O(this, lVar2, true, false, true, 2);
                lVar.B(gVar.c((k) status));
            } else if (M()) {
                this.f8183q = new j();
                Q();
            }
        }
    }

    public final void P(@NotNull RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        recyclerView.setAdapter(this);
        recyclerView.getContext();
        ScrollControlLayoutManager scrollControlLayoutManager = new ScrollControlLayoutManager(this.f14957f);
        scrollControlLayoutManager.U = true;
        recyclerView.setLayoutManager(scrollControlLayoutManager);
        scrollControlLayoutManager.S = this.f14959i;
        recyclerView.setItemAnimator(null);
        recyclerView.i(new a(scrollControlLayoutManager, this));
    }

    public final void Q() {
        l lVar = this.f8180n;
        O(this, lVar, false, true, true, 1);
        lVar.D(this.f8184r, true);
        this.f8182p.z(this.f8185s);
        this.f8181o.C(this.f8176j.a());
    }

    public final void R() {
        ArrayList arrayList = new ArrayList();
        int i10 = this.f8187v;
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(this.f8176j.f());
        }
        l lVar = new l(null, arrayList);
        l lVar2 = this.f8180n;
        if (lVar2.f14973d != null) {
            if (lVar2.h) {
                lVar2.h = false;
                lVar2.p(lVar2.v(), lVar2.f14973d.i());
            }
            lVar2.f14973d = null;
        }
        lVar2.f14973d = lVar;
        lVar2.x();
    }

    public final void S(@NotNull List<? extends T> contents, boolean z10) {
        d9.h iVar;
        Intrinsics.checkNotNullParameter(contents, "contents");
        List<? extends T> list = contents;
        ArrayList arrayList = new ArrayList(zr.q.i(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f8176j.g(it.next()));
        }
        this.f8184r = arrayList;
        if (M()) {
            iVar = new j();
        } else {
            iVar = new d9.i(z10);
        }
        N(iVar, true);
    }

    @Override // d9.q
    public final Integer b(int i10) {
        p pVar;
        Object w10 = z.w(i10, this.f8184r);
        if (w10 instanceof p) {
            pVar = (p) w10;
        } else {
            pVar = null;
        }
        if (pVar == null) {
            return null;
        }
        return Integer.valueOf(pVar.e());
    }

    @Override // d9.q
    public final boolean g(int i10) {
        if (this.f8184r.size() <= i10) {
            return false;
        }
        return this.f8184r.get(i10) instanceof p;
    }

    public View h(@NotNull RecyclerView parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return null;
    }

    @Override // d9.q
    public final int i(int i10) {
        boolean z10;
        if (this.f8184r.size() <= i10 && this.f8180n.i() <= i10) {
            return -1;
        }
        while (-1 < i10) {
            if (this.f8184r.size() <= i10) {
                z10 = false;
            } else {
                z10 = this.f8184r.get(i10) instanceof p;
            }
            if (z10) {
                return i10;
            }
            i10--;
        }
        return -1;
    }
}
