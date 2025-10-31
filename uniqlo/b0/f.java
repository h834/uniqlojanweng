package b0;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: DependencyNode.java */
/* loaded from: classes.dex */
public class f implements d {

    /* renamed from: d, reason: collision with root package name */
    public final p f6351d;

    /* renamed from: f, reason: collision with root package name */
    public int f6353f;

    /* renamed from: g, reason: collision with root package name */
    public int f6354g;

    /* renamed from: a, reason: collision with root package name */
    public p f6348a = null;

    /* renamed from: b, reason: collision with root package name */
    public boolean f6349b = false;

    /* renamed from: c, reason: collision with root package name */
    public boolean f6350c = false;

    /* renamed from: e, reason: collision with root package name */
    public a f6352e = a.UNKNOWN;
    public int h = 1;

    /* renamed from: i, reason: collision with root package name */
    public g f6355i = null;

    /* renamed from: j, reason: collision with root package name */
    public boolean f6356j = false;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f6357k = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f6358l = new ArrayList();

    /* compiled from: DependencyNode.java */
    /* loaded from: classes.dex */
    public enum a {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public f(p pVar) {
        this.f6351d = pVar;
    }

    @Override // b0.d
    public final void a(d dVar) {
        ArrayList arrayList = this.f6358l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((f) it.next()).f6356j) {
                return;
            }
        }
        this.f6350c = true;
        p pVar = this.f6348a;
        if (pVar != null) {
            pVar.a(this);
        }
        if (this.f6349b) {
            this.f6351d.a(this);
            return;
        }
        Iterator it2 = arrayList.iterator();
        f fVar = null;
        int i10 = 0;
        while (it2.hasNext()) {
            f fVar2 = (f) it2.next();
            if (!(fVar2 instanceof g)) {
                i10++;
                fVar = fVar2;
            }
        }
        if (fVar != null && i10 == 1 && fVar.f6356j) {
            g gVar = this.f6355i;
            if (gVar != null) {
                if (gVar.f6356j) {
                    this.f6353f = this.h * gVar.f6354g;
                } else {
                    return;
                }
            }
            d(fVar.f6354g + this.f6353f);
        }
        p pVar2 = this.f6348a;
        if (pVar2 != null) {
            pVar2.a(this);
        }
    }

    public final void b(d dVar) {
        this.f6357k.add(dVar);
        if (this.f6356j) {
            dVar.a(dVar);
        }
    }

    public final void c() {
        this.f6358l.clear();
        this.f6357k.clear();
        this.f6356j = false;
        this.f6354g = 0;
        this.f6350c = false;
        this.f6349b = false;
    }

    public void d(int i10) {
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

    public final String toString() {
        Object obj;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f6351d.f6375b.f51k0);
        sb2.append(":");
        sb2.append(this.f6352e);
        sb2.append("(");
        if (this.f6356j) {
            obj = Integer.valueOf(this.f6354g);
        } else {
            obj = "unresolved";
        }
        sb2.append(obj);
        sb2.append(") <t=");
        sb2.append(this.f6358l.size());
        sb2.append(":d=");
        sb2.append(this.f6357k.size());
        sb2.append(">");
        return sb2.toString();
    }
}
