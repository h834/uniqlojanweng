package gp;

import a2.p;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import zl.g0;

/* compiled from: NestedGroup.java */
/* loaded from: classes2.dex */
public abstract class j implements d, f {

    /* renamed from: a, reason: collision with root package name */
    public final a f14969a = new a();

    /* compiled from: NestedGroup.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final ArrayList f14970a = new ArrayList();

        public final void a(d dVar, int i10, g0 g0Var) {
            ArrayList arrayList = this.f14970a;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size >= 0) {
                    ((f) arrayList.get(size)).c(dVar, i10, g0Var);
                } else {
                    return;
                }
            }
        }

        public final void b(d dVar, int i10, int i11) {
            ArrayList arrayList = this.f14970a;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size >= 0) {
                    ((f) arrayList.get(size)).f(dVar, i10, i11);
                } else {
                    return;
                }
            }
        }

        public final void c(d dVar, int i10, int i11, Object obj) {
            ArrayList arrayList = this.f14970a;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size >= 0) {
                    ((f) arrayList.get(size)).j(dVar, i10, i11, obj);
                } else {
                    return;
                }
            }
        }

        public final void d(d dVar, int i10, int i11) {
            ArrayList arrayList = this.f14970a;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size >= 0) {
                    ((f) arrayList.get(size)).k(dVar, i10, i11);
                } else {
                    return;
                }
            }
        }

        public final void e(d dVar, int i10, int i11) {
            ArrayList arrayList = this.f14970a;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size >= 0) {
                    ((f) arrayList.get(size)).e(dVar, i10, i11);
                } else {
                    return;
                }
            }
        }
    }

    @NonNull
    public abstract d a(int i10);

    public abstract int b();

    public void c(@NonNull d dVar, int i10, g0 g0Var) {
        this.f14969a.a(this, m(dVar) + i10, g0Var);
    }

    @Override // gp.d
    public final void d(@NonNull f fVar) {
        a aVar = this.f14969a;
        synchronized (aVar.f14970a) {
            if (!aVar.f14970a.contains(fVar)) {
                aVar.f14970a.add(fVar);
            } else {
                throw new IllegalStateException("Observer " + fVar + " is already registered.");
            }
        }
    }

    public void f(@NonNull d dVar, int i10, int i11) {
        int m4 = m(dVar);
        this.f14969a.b(this, i10 + m4, m4 + i11);
    }

    @Override // gp.d
    public final int g(@NonNull i iVar) {
        int i10 = 0;
        for (int i11 = 0; i11 < b(); i11++) {
            d a10 = a(i11);
            int g4 = a10.g(iVar);
            if (g4 >= 0) {
                return g4 + i10;
            }
            i10 += a10.i();
        }
        return -1;
    }

    @Override // gp.d
    @NonNull
    public final i getItem(int i10) {
        int i11 = 0;
        int i12 = 0;
        while (i11 < b()) {
            d a10 = a(i11);
            int i13 = a10.i() + i12;
            if (i13 > i10) {
                return a10.getItem(i10 - i12);
            }
            i11++;
            i12 = i13;
        }
        StringBuilder l10 = p.l("Wanted item at ", i10, " but there are only ");
        l10.append(i());
        l10.append(" items");
        throw new IndexOutOfBoundsException(l10.toString());
    }

    @Override // gp.d
    public final void h(@NonNull f fVar) {
        a aVar = this.f14969a;
        synchronized (aVar.f14970a) {
            aVar.f14970a.remove(aVar.f14970a.indexOf(fVar));
        }
    }

    @Override // gp.d
    public final int i() {
        int i10 = 0;
        for (int i11 = 0; i11 < b(); i11++) {
            i10 += a(i11).i();
        }
        return i10;
    }

    public void j(@NonNull d dVar, int i10, int i11, Object obj) {
        this.f14969a.c(this, m(dVar) + i10, i11, obj);
    }

    public void l(int i10, @NonNull d dVar) {
        int m4 = m(dVar) + i10;
        ArrayList arrayList = this.f14969a.f14970a;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size >= 0) {
                ((f) arrayList.get(size)).l(m4, this);
            } else {
                return;
            }
        }
    }

    public final int m(@NonNull d dVar) {
        int n10 = n(dVar);
        int i10 = 0;
        for (int i11 = 0; i11 < n10; i11++) {
            i10 += a(i11).i();
        }
        return i10;
    }

    public abstract int n(@NonNull d dVar);

    public final void o(int i10, int i11) {
        this.f14969a.d(this, i10, i11);
    }

    public final void p(int i10, int i11) {
        this.f14969a.e(this, i10, i11);
    }
}
