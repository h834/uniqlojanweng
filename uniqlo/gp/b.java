package gp;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import zl.g0;

/* compiled from: ExpandableGroup.java */
/* loaded from: classes2.dex */
public final class b extends j {

    /* renamed from: b, reason: collision with root package name */
    public boolean f14952b;

    /* renamed from: c, reason: collision with root package name */
    public final d f14953c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f14954d;

    /* JADX WARN: Multi-variable type inference failed */
    public b(hp.a aVar) {
        this.f14952b = false;
        this.f14954d = new ArrayList();
        this.f14953c = aVar;
        ((c) aVar).j(this);
    }

    @Override // gp.j
    @NonNull
    public final d a(int i10) {
        if (i10 == 0) {
            return this.f14953c;
        }
        return (d) this.f14954d.get(i10 - 1);
    }

    @Override // gp.j
    public final int b() {
        int i10;
        if (this.f14952b) {
            i10 = this.f14954d.size();
        } else {
            i10 = 0;
        }
        return i10 + 1;
    }

    @Override // gp.j, gp.f
    public final void c(@NonNull d dVar, int i10, g0 g0Var) {
        if (r(dVar)) {
            super.c(dVar, i10, g0Var);
        }
    }

    @Override // gp.f
    public final void e(@NonNull d dVar, int i10, int i11) {
        if (r(dVar)) {
            this.f14969a.e(this, m(dVar) + i10, i11);
        }
    }

    @Override // gp.j, gp.f
    public final void f(@NonNull d dVar, int i10, int i11) {
        if (r(dVar)) {
            super.f(dVar, i10, i11);
        }
    }

    @Override // gp.j, gp.f
    public final void j(@NonNull d dVar, int i10, int i11, Object obj) {
        if (r(dVar)) {
            super.j(dVar, i10, i11, obj);
        }
    }

    @Override // gp.f
    public final void k(@NonNull d dVar, int i10, int i11) {
        if (r(dVar)) {
            this.f14969a.d(this, m(dVar) + i10, i11);
        }
    }

    @Override // gp.j, gp.f
    public final void l(int i10, @NonNull d dVar) {
        if (r(dVar)) {
            super.l(i10, dVar);
        }
    }

    @Override // gp.j
    public final int n(@NonNull d dVar) {
        if (dVar == this.f14953c) {
            return 0;
        }
        int indexOf = this.f14954d.indexOf(dVar);
        if (indexOf >= 0) {
            return indexOf + 1;
        }
        return -1;
    }

    public final void q(@NonNull d dVar) {
        ((i) dVar).f14967a = this;
        boolean z10 = this.f14952b;
        ArrayList arrayList = this.f14954d;
        if (z10) {
            int i10 = i();
            arrayList.add(dVar);
            o(i10, 1);
            return;
        }
        arrayList.add(dVar);
    }

    public final boolean r(d dVar) {
        if (!this.f14952b && dVar != this.f14953c) {
            return false;
        }
        return true;
    }

    public final void s() {
        int i10 = i();
        this.f14952b = !this.f14952b;
        int i11 = i();
        if (i10 > i11) {
            p(i11, i10 - i11);
        } else {
            o(i10, i11 - i10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(hp.a aVar, boolean z10) {
        this.f14952b = false;
        this.f14954d = new ArrayList();
        this.f14953c = aVar;
        ((c) aVar).j(this);
        this.f14952b = z10;
    }
}
