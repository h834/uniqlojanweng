package gp;

import a2.p;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.m;
import androidx.recyclerview.widget.s;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: Section.java */
/* loaded from: classes2.dex */
public class l extends j {

    /* renamed from: b, reason: collision with root package name */
    public d f14971b;

    /* renamed from: c, reason: collision with root package name */
    public d f14972c;

    /* renamed from: d, reason: collision with root package name */
    public d f14973d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList<d> f14974e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f14975f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f14976g;
    public boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final a f14977i;

    /* compiled from: Section.java */
    /* loaded from: classes2.dex */
    public class a implements s {
        public a() {
        }

        @Override // androidx.recyclerview.widget.s
        public final void a(Object obj, int i10, int i11) {
            l lVar = l.this;
            lVar.f14969a.c(lVar, lVar.v() + i10, i11, obj);
        }

        @Override // androidx.recyclerview.widget.s
        public final void b(int i10, int i11) {
            l lVar = l.this;
            int v4 = lVar.v();
            lVar.f14969a.b(lVar, i10 + v4, v4 + i11);
        }

        @Override // androidx.recyclerview.widget.s
        public final void c(int i10, int i11) {
            l lVar = l.this;
            lVar.o(lVar.v() + i10, i11);
        }

        @Override // androidx.recyclerview.widget.s
        public final void d(int i10, int i11) {
            l lVar = l.this;
            lVar.p(lVar.v() + i10, i11);
        }
    }

    public l() {
        this(null, new ArrayList());
    }

    public final void A() {
        d dVar = this.f14971b;
        if (dVar == null) {
            return;
        }
        dVar.h(this);
        int v4 = v();
        this.f14971b = null;
        int v10 = v();
        if (v4 > 0) {
            p(0, v4);
        }
        if (v10 > 0) {
            o(0, v10);
        }
    }

    public final void B(@NonNull i iVar) {
        if (iVar != null) {
            d dVar = this.f14972c;
            if (dVar != null) {
                dVar.h(this);
            }
            int t7 = t();
            this.f14972c = iVar;
            iVar.f14967a = this;
            int t10 = t();
            if (t7 > 0) {
                p(w(), t7);
            }
            if (t10 > 0) {
                o(w(), t10);
                return;
            }
            return;
        }
        throw new NullPointerException("Footer can't be null.  Please use removeFooter() instead!");
    }

    public final void C(@NonNull i iVar) {
        if (iVar != null) {
            d dVar = this.f14971b;
            if (dVar != null) {
                dVar.h(this);
            }
            int v4 = v();
            this.f14971b = iVar;
            iVar.f14967a = this;
            int v10 = v();
            if (v4 > 0) {
                p(0, v4);
            }
            if (v10 > 0) {
                o(0, v10);
                return;
            }
            return;
        }
        throw new NullPointerException("Header can't be null.  Please use removeHeader() instead!");
    }

    public final void D(@NonNull Collection<? extends d> collection, boolean z10) {
        ArrayList<d> arrayList = this.f14974e;
        m.d a10 = m.a(new gp.a(new ArrayList(arrayList), collection), z10);
        Iterator<d> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().h(this);
        }
        arrayList.clear();
        arrayList.addAll(collection);
        Iterator<? extends d> it2 = collection.iterator();
        while (it2.hasNext()) {
            it2.next().d(this);
        }
        a10.a(this.f14977i);
        x();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean] */
    @Override // gp.j
    @NonNull
    public final d a(int i10) {
        Object[] objArr;
        Object[] objArr2;
        char c10;
        boolean z10 = true;
        if (u() > 0) {
            objArr = true;
        } else {
            objArr = false;
        }
        if (objArr != false && i10 == 0) {
            return this.f14971b;
        }
        int u = i10 - u();
        ?? r02 = this.h;
        if (r02 > 0) {
            objArr2 = true;
        } else {
            objArr2 = false;
        }
        if (objArr2 != false && u == 0) {
            return this.f14973d;
        }
        int i11 = u - (r02 == true ? 1 : 0);
        ArrayList<d> arrayList = this.f14974e;
        if (i11 == arrayList.size()) {
            d dVar = this.f14972c;
            if (dVar != null && this.f14976g) {
                c10 = 1;
            } else {
                c10 = 0;
            }
            if (c10 <= 0) {
                z10 = false;
            }
            if (z10) {
                return dVar;
            }
            StringBuilder l10 = p.l("Wanted group at position ", i11, " but there are only ");
            l10.append(b());
            l10.append(" groups");
            throw new IndexOutOfBoundsException(l10.toString());
        }
        return arrayList.get(i11);
    }

    @Override // gp.j
    public final int b() {
        int i10;
        int u = u();
        if (this.f14972c != null && this.f14976g) {
            i10 = 1;
        } else {
            i10 = 0;
        }
        return this.f14974e.size() + i10 + u + (this.h ? 1 : 0);
    }

    @Override // gp.f
    public final void e(@NonNull d dVar, int i10, int i11) {
        this.f14969a.e(this, m(dVar) + i10, i11);
        x();
    }

    @Override // gp.f
    public final void k(@NonNull d dVar, int i10, int i11) {
        this.f14969a.d(this, m(dVar) + i10, i11);
        x();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [boolean] */
    @Override // gp.j
    public final int n(@NonNull d dVar) {
        Object[] objArr;
        Object[] objArr2;
        char c10;
        boolean z10 = true;
        if (u() > 0) {
            objArr = true;
        } else {
            objArr = false;
        }
        if (objArr != false && dVar == this.f14971b) {
            return 0;
        }
        int u = u() + 0;
        ?? r32 = this.h;
        if (r32 > 0) {
            objArr2 = true;
        } else {
            objArr2 = false;
        }
        if (objArr2 != false && dVar == this.f14973d) {
            return u;
        }
        int i10 = u + (r32 == true ? 1 : 0);
        ArrayList<d> arrayList = this.f14974e;
        int indexOf = arrayList.indexOf(dVar);
        if (indexOf >= 0) {
            return i10 + indexOf;
        }
        int size = arrayList.size() + i10;
        d dVar2 = this.f14972c;
        if (dVar2 != null && this.f14976g) {
            c10 = 1;
        } else {
            c10 = 0;
        }
        if (c10 <= 0) {
            z10 = false;
        }
        if (z10 && dVar2 == dVar) {
            return size;
        }
        return -1;
    }

    public final void q(@NonNull d dVar) {
        dVar.d(this);
        int w10 = w();
        this.f14974e.add(dVar);
        o(w10, dVar.i());
        x();
    }

    public final void r(@NonNull Collection<? extends d> collection) {
        if (collection.isEmpty()) {
            return;
        }
        Iterator<? extends d> it = collection.iterator();
        while (it.hasNext()) {
            it.next().d(this);
        }
        int w10 = w();
        this.f14974e.addAll(collection);
        o(w10, g.b(collection));
        x();
    }

    public final void s() {
        ArrayList<d> arrayList = this.f14974e;
        if (arrayList.isEmpty()) {
            return;
        }
        z(new ArrayList(arrayList));
    }

    public final int t() {
        boolean z10;
        d dVar = this.f14972c;
        if (dVar != null && this.f14976g) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return 0;
        }
        return dVar.i();
    }

    public final int u() {
        if (this.f14971b != null && this.f14976g) {
            return 1;
        }
        return 0;
    }

    public final int v() {
        if (u() == 0) {
            return 0;
        }
        return this.f14971b.i();
    }

    public final int w() {
        int b9;
        d dVar;
        boolean z10 = this.h;
        if (z10) {
            if (z10 && (dVar = this.f14973d) != null) {
                b9 = dVar.i();
            } else {
                b9 = 0;
            }
        } else {
            b9 = g.b(this.f14974e);
        }
        return v() + b9;
    }

    public final void x() {
        boolean z10;
        int i10;
        d dVar;
        ArrayList<d> arrayList = this.f14974e;
        if (!arrayList.isEmpty() && g.b(arrayList) != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            if (this.f14975f) {
                if (this.f14976g || this.h) {
                    int v4 = v();
                    if (this.h && (dVar = this.f14973d) != null) {
                        i10 = dVar.i();
                    } else {
                        i10 = 0;
                    }
                    int t7 = t() + i10 + v4;
                    this.f14976g = false;
                    this.h = false;
                    p(0, t7);
                    return;
                }
                return;
            }
            if (!this.h && this.f14973d != null) {
                this.h = true;
                o(v(), this.f14973d.i());
            }
            if (!this.f14976g) {
                this.f14976g = true;
                o(0, v());
                o(w(), t());
                return;
            }
            return;
        }
        if (this.h && this.f14973d != null) {
            this.h = false;
            p(v(), this.f14973d.i());
        }
        if (!this.f14976g) {
            this.f14976g = true;
            o(0, v());
            o(w(), t());
        }
    }

    public final void y(@NonNull d dVar) {
        ((i) dVar).f14967a = null;
        int m4 = m(dVar);
        this.f14974e.remove(dVar);
        p(m4, 1);
        x();
    }

    public final void z(@NonNull Collection<? extends d> collection) {
        if (collection.isEmpty()) {
            return;
        }
        Iterator<? extends d> it = collection.iterator();
        while (it.hasNext()) {
            it.next().h(this);
        }
        for (d dVar : collection) {
            int m4 = m(dVar);
            this.f14974e.remove(dVar);
            p(m4, dVar.i());
        }
        x();
    }

    public l(hp.a aVar) {
        this(aVar, new ArrayList());
    }

    public l(hp.a aVar, @NonNull ArrayList arrayList) {
        this.f14974e = new ArrayList<>();
        this.f14975f = false;
        this.f14976g = true;
        this.h = false;
        this.f14977i = new a();
        this.f14971b = aVar;
        if (aVar != null) {
            aVar.f14967a = this;
        }
        r(arrayList);
    }
}
