package w5;

import android.graphics.Path;
import b6.q;
import java.util.ArrayList;
import java.util.List;
import x5.a;

/* compiled from: ShapeContent.java */
/* loaded from: classes.dex */
public final class p implements l, a.InterfaceC0510a {

    /* renamed from: b, reason: collision with root package name */
    public final boolean f34045b;

    /* renamed from: c, reason: collision with root package name */
    public final u5.i f34046c;

    /* renamed from: d, reason: collision with root package name */
    public final x5.a<?, Path> f34047d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f34048e;

    /* renamed from: a, reason: collision with root package name */
    public final Path f34044a = new Path();

    /* renamed from: f, reason: collision with root package name */
    public final n2.p f34049f = new n2.p(1);

    public p(u5.i iVar, c6.b bVar, b6.o oVar) {
        oVar.getClass();
        this.f34045b = oVar.f6645d;
        this.f34046c = iVar;
        x5.a<?, Path> b9 = oVar.f6644c.b();
        this.f34047d = b9;
        bVar.e(b9);
        b9.a(this);
    }

    @Override // x5.a.InterfaceC0510a
    public final void a() {
        this.f34048e = false;
        this.f34046c.invalidateSelf();
    }

    @Override // w5.b
    public final void b(List<b> list, List<b> list2) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i10 < arrayList.size()) {
                b bVar = (b) arrayList.get(i10);
                if (bVar instanceof r) {
                    r rVar = (r) bVar;
                    if (rVar.f34057c == q.a.SIMULTANEOUSLY) {
                        ((List) this.f34049f.f23956a).add(rVar);
                        rVar.c(this);
                    }
                }
                i10++;
            } else {
                return;
            }
        }
    }

    @Override // w5.l
    public final Path g() {
        boolean z10 = this.f34048e;
        Path path = this.f34044a;
        if (z10) {
            return path;
        }
        path.reset();
        if (this.f34045b) {
            this.f34048e = true;
            return path;
        }
        path.set(this.f34047d.f());
        path.setFillType(Path.FillType.EVEN_ODD);
        this.f34049f.a(path);
        this.f34048e = true;
        return path;
    }
}
