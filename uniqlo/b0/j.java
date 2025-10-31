package b0;

/* compiled from: GuidelineReference.java */
/* loaded from: classes.dex */
public final class j extends p {
    public j(a0.g gVar) {
        super(gVar);
        gVar.f39d.f();
        gVar.f41e.f();
        this.f6379f = ((a0.j) gVar).f107w0;
    }

    @Override // b0.p, b0.d
    public final void a(d dVar) {
        f fVar = this.h;
        if (!fVar.f6350c || fVar.f6356j) {
            return;
        }
        fVar.d((int) ((((f) fVar.f6358l.get(0)).f6354g * ((a0.j) this.f6375b).f103s0) + 0.5f));
    }

    @Override // b0.p
    public final void d() {
        a0.g gVar = this.f6375b;
        a0.j jVar = (a0.j) gVar;
        int i10 = jVar.f104t0;
        int i11 = jVar.f105u0;
        int i12 = jVar.f107w0;
        f fVar = this.h;
        if (i12 == 1) {
            if (i10 != -1) {
                fVar.f6358l.add(gVar.W.f39d.h);
                this.f6375b.W.f39d.h.f6357k.add(fVar);
                fVar.f6353f = i10;
            } else if (i11 != -1) {
                fVar.f6358l.add(gVar.W.f39d.f6381i);
                this.f6375b.W.f39d.f6381i.f6357k.add(fVar);
                fVar.f6353f = -i11;
            } else {
                fVar.f6349b = true;
                fVar.f6358l.add(gVar.W.f39d.f6381i);
                this.f6375b.W.f39d.f6381i.f6357k.add(fVar);
            }
            m(this.f6375b.f39d.h);
            m(this.f6375b.f39d.f6381i);
            return;
        }
        if (i10 != -1) {
            fVar.f6358l.add(gVar.W.f41e.h);
            this.f6375b.W.f41e.h.f6357k.add(fVar);
            fVar.f6353f = i10;
        } else if (i11 != -1) {
            fVar.f6358l.add(gVar.W.f41e.f6381i);
            this.f6375b.W.f41e.f6381i.f6357k.add(fVar);
            fVar.f6353f = -i11;
        } else {
            fVar.f6349b = true;
            fVar.f6358l.add(gVar.W.f41e.f6381i);
            this.f6375b.W.f41e.f6381i.f6357k.add(fVar);
        }
        m(this.f6375b.f41e.h);
        m(this.f6375b.f41e.f6381i);
    }

    @Override // b0.p
    public final void e() {
        a0.g gVar = this.f6375b;
        int i10 = ((a0.j) gVar).f107w0;
        f fVar = this.h;
        if (i10 == 1) {
            gVar.f36b0 = fVar.f6354g;
        } else {
            gVar.f38c0 = fVar.f6354g;
        }
    }

    @Override // b0.p
    public final void f() {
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
