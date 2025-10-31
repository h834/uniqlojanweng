package b0;

import b0.f;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: HelperReferences.java */
/* loaded from: classes.dex */
public final class k extends p {
    public k(a0.g gVar) {
        super(gVar);
    }

    @Override // b0.p, b0.d
    public final void a(d dVar) {
        a0.b bVar = (a0.b) this.f6375b;
        int i10 = bVar.f4u0;
        f fVar = this.h;
        Iterator it = fVar.f6358l.iterator();
        int i11 = 0;
        int i12 = -1;
        while (it.hasNext()) {
            int i13 = ((f) it.next()).f6354g;
            if (i12 == -1 || i13 < i12) {
                i12 = i13;
            }
            if (i11 < i13) {
                i11 = i13;
            }
        }
        if (i10 != 0 && i10 != 2) {
            fVar.d(i11 + bVar.f6w0);
        } else {
            fVar.d(i12 + bVar.f6w0);
        }
    }

    @Override // b0.p
    public final void d() {
        a0.g gVar = this.f6375b;
        if (gVar instanceof a0.b) {
            f fVar = this.h;
            fVar.f6349b = true;
            a0.b bVar = (a0.b) gVar;
            int i10 = bVar.f4u0;
            boolean z10 = bVar.f5v0;
            ArrayList arrayList = fVar.f6358l;
            int i11 = 0;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 == 3) {
                            fVar.f6352e = f.a.BOTTOM;
                            while (i11 < bVar.f111t0) {
                                a0.g gVar2 = bVar.f110s0[i11];
                                if (z10 || gVar2.f49j0 != 8) {
                                    f fVar2 = gVar2.f41e.f6381i;
                                    fVar2.f6357k.add(fVar);
                                    arrayList.add(fVar2);
                                }
                                i11++;
                            }
                            m(this.f6375b.f41e.h);
                            m(this.f6375b.f41e.f6381i);
                            return;
                        }
                        return;
                    }
                    fVar.f6352e = f.a.TOP;
                    while (i11 < bVar.f111t0) {
                        a0.g gVar3 = bVar.f110s0[i11];
                        if (z10 || gVar3.f49j0 != 8) {
                            f fVar3 = gVar3.f41e.h;
                            fVar3.f6357k.add(fVar);
                            arrayList.add(fVar3);
                        }
                        i11++;
                    }
                    m(this.f6375b.f41e.h);
                    m(this.f6375b.f41e.f6381i);
                    return;
                }
                fVar.f6352e = f.a.RIGHT;
                while (i11 < bVar.f111t0) {
                    a0.g gVar4 = bVar.f110s0[i11];
                    if (z10 || gVar4.f49j0 != 8) {
                        f fVar4 = gVar4.f39d.f6381i;
                        fVar4.f6357k.add(fVar);
                        arrayList.add(fVar4);
                    }
                    i11++;
                }
                m(this.f6375b.f39d.h);
                m(this.f6375b.f39d.f6381i);
                return;
            }
            fVar.f6352e = f.a.LEFT;
            while (i11 < bVar.f111t0) {
                a0.g gVar5 = bVar.f110s0[i11];
                if (z10 || gVar5.f49j0 != 8) {
                    f fVar5 = gVar5.f39d.h;
                    fVar5.f6357k.add(fVar);
                    arrayList.add(fVar5);
                }
                i11++;
            }
            m(this.f6375b.f39d.h);
            m(this.f6375b.f39d.f6381i);
        }
    }

    @Override // b0.p
    public final void e() {
        a0.g gVar = this.f6375b;
        if (gVar instanceof a0.b) {
            int i10 = ((a0.b) gVar).f4u0;
            f fVar = this.h;
            if (i10 != 0 && i10 != 1) {
                gVar.f38c0 = fVar.f6354g;
            } else {
                gVar.f36b0 = fVar.f6354g;
            }
        }
    }

    @Override // b0.p
    public final void f() {
        this.f6376c = null;
        this.h.c();
    }

    @Override // b0.p
    public final boolean k() {
        return false;
    }

    public final void m(f fVar) {
        f fVar2 = this.h;
        fVar2.f6357k.add(fVar);
        fVar.f6358l.add(fVar2);
    }
}
