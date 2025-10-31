package gp;

import ag.x;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m;
import androidx.recyclerview.widget.s;
import gp.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import zl.g0;

/* compiled from: GroupAdapter.java */
/* loaded from: classes2.dex */
public class e<VH extends h> extends RecyclerView.f<VH> implements f {

    /* renamed from: e, reason: collision with root package name */
    public k f14956e;

    /* renamed from: g, reason: collision with root package name */
    public i f14958g;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f14955d = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public int f14957f = 1;
    public final a h = new a();

    /* renamed from: i, reason: collision with root package name */
    public final b f14959i = new b();

    /* compiled from: GroupAdapter.java */
    /* loaded from: classes2.dex */
    public class a implements s {
        public a() {
        }

        @Override // androidx.recyclerview.widget.s
        public final void a(Object obj, int i10, int i11) {
            e.this.f5550a.d(obj, i10, i11);
        }

        @Override // androidx.recyclerview.widget.s
        public final void b(int i10, int i11) {
            e.this.f5550a.c(i10, i11);
        }

        @Override // androidx.recyclerview.widget.s
        public final void c(int i10, int i11) {
            e.this.f5550a.e(i10, i11);
        }

        @Override // androidx.recyclerview.widget.s
        public final void d(int i10, int i11) {
            e.this.f5550a.f(i10, i11);
        }
    }

    /* compiled from: GroupAdapter.java */
    /* loaded from: classes2.dex */
    public class b extends GridLayoutManager.c {
        public b() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public final int c(int i10) {
            e eVar = e.this;
            try {
                return eVar.I(i10).q(eVar.f14957f);
            } catch (IndexOutOfBoundsException unused) {
                return eVar.f14957f;
            }
        }
    }

    public final void C(int i10, @NonNull l lVar) {
        if (lVar != null) {
            lVar.d(this);
            this.f14955d.add(i10, lVar);
            this.f5550a.e(J(i10), lVar.i());
            return;
        }
        throw new RuntimeException("Group cannot be null");
    }

    public final void D(@NonNull d dVar) {
        if (dVar != null) {
            int m4 = m();
            dVar.d(this);
            this.f14955d.add(dVar);
            this.f5550a.e(m4, dVar.i());
            return;
        }
        throw new RuntimeException("Group cannot be null");
    }

    public final void E(@NonNull Collection<? extends d> collection) {
        if (!collection.contains(null)) {
            int m4 = m();
            int i10 = 0;
            for (d dVar : collection) {
                i10 += dVar.i();
                dVar.d(this);
            }
            this.f14955d.addAll(collection);
            this.f5550a.e(m4, i10);
            return;
        }
        throw new RuntimeException("List of groups can't contain null!");
    }

    public final void F() {
        ArrayList arrayList = this.f14955d;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((d) it.next()).h(this);
        }
        arrayList.clear();
        p();
    }

    public final int G(@NonNull d dVar) {
        ArrayList arrayList = this.f14955d;
        int indexOf = arrayList.indexOf(dVar);
        if (indexOf == -1) {
            return -1;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < indexOf; i11++) {
            i10 += ((d) arrayList.get(i11)).i();
        }
        return i10;
    }

    public final int H(@NonNull i iVar) {
        Iterator it = this.f14955d.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            d dVar = (d) it.next();
            int g4 = dVar.g(iVar);
            if (g4 >= 0) {
                return g4 + i10;
            }
            i10 += dVar.i();
        }
        return -1;
    }

    @NonNull
    public final i I(int i10) {
        return g.a(i10, this.f14955d);
    }

    public final int J(int i10) {
        int i11 = 0;
        Iterator it = this.f14955d.subList(0, i10).iterator();
        while (it.hasNext()) {
            i11 += ((d) it.next()).i();
        }
        return i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    /* renamed from: K, reason: merged with bridge method [inline-methods] */
    public void x(@NonNull VH vh2) {
        vh2.u.t(vh2);
    }

    public final void L(@NonNull Collection<? extends d> collection) {
        ArrayList arrayList = this.f14955d;
        m.d a10 = m.a(new gp.a(new ArrayList(arrayList), collection), true);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((d) it.next()).h(this);
        }
        arrayList.clear();
        arrayList.addAll(collection);
        Iterator it2 = ((ArrayList) collection).iterator();
        while (it2.hasNext()) {
            ((d) it2.next()).d(this);
        }
        a10.a(this.h);
    }

    @Override // gp.f
    public final void c(@NonNull d dVar, int i10, g0 g0Var) {
        this.f5550a.d(g0Var, G(dVar) + i10, 1);
    }

    @Override // gp.f
    public final void e(@NonNull d dVar, int i10, int i11) {
        this.f5550a.f(G(dVar) + i10, i11);
    }

    @Override // gp.f
    public final void f(@NonNull d dVar, int i10, int i11) {
        int G = G(dVar);
        this.f5550a.c(i10 + G, G + i11);
    }

    @Override // gp.f
    public final void j(@NonNull d dVar, int i10, int i11, Object obj) {
        this.f5550a.d(obj, G(dVar) + i10, i11);
    }

    @Override // gp.f
    public final void k(@NonNull d dVar, int i10, int i11) {
        this.f5550a.e(G(dVar) + i10, i11);
    }

    @Override // gp.f
    public final void l(int i10, @NonNull d dVar) {
        q(G(dVar) + i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int m() {
        return g.b(this.f14955d);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final long n(int i10) {
        return I(i10).p();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int o(int i10) {
        i I = I(i10);
        this.f14958g = I;
        if (I != null) {
            return I.e();
        }
        throw new RuntimeException(x.f("Invalid position ", i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final /* bridge */ /* synthetic */ void s(@NonNull RecyclerView.d0 d0Var, int i10) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void t(@NonNull RecyclerView.d0 d0Var, int i10, @NonNull List list) {
        I(i10).m((h) d0Var, i10, list, this.f14956e);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    @NonNull
    public final RecyclerView.d0 u(@NonNull RecyclerView recyclerView, int i10) {
        i iVar;
        LayoutInflater from = LayoutInflater.from(recyclerView.getContext());
        i iVar2 = this.f14958g;
        if (iVar2 != null && iVar2.e() == i10) {
            iVar = this.f14958g;
        } else {
            for (int i11 = 0; i11 < m(); i11++) {
                i I = I(i11);
                if (I.e() == i10) {
                    iVar = I;
                }
            }
            throw new IllegalStateException(x.f("Could not find model for view type: ", i10));
        }
        return iVar.n(from.inflate(iVar.e(), (ViewGroup) recyclerView, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final boolean w(@NonNull RecyclerView.d0 d0Var) {
        ((h) d0Var).u.getClass();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void y(@NonNull RecyclerView.d0 d0Var) {
        h hVar = (h) d0Var;
        hVar.u.u(hVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void z(@NonNull RecyclerView.d0 d0Var) {
        h hVar = (h) d0Var;
        hVar.u.v(hVar);
    }
}
