package b0;

import b0.f;
import java.util.Iterator;

/* compiled from: DimensionDependency.java */
/* loaded from: classes.dex */
public class g extends f {

    /* renamed from: m, reason: collision with root package name */
    public int f6359m;

    public g(p pVar) {
        super(pVar);
        if (pVar instanceof l) {
            this.f6352e = f.a.HORIZONTAL_DIMENSION;
        } else {
            this.f6352e = f.a.VERTICAL_DIMENSION;
        }
    }

    @Override // b0.f
    public final void d(int i10) {
        if (this.f6356j) {
            return;
        }
        this.f6356j = true;
        this.f6354g = i10;
        Iterator it = this.f6357k.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            dVar.a(dVar);
        }
    }
}
