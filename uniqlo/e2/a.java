package e2;

import d2.y;
import java.util.ArrayList;

/* compiled from: BaseDataSource.java */
/* loaded from: classes.dex */
public abstract class a implements androidx.media3.datasource.a {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f12399a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList<i> f12400b = new ArrayList<>(1);

    /* renamed from: c, reason: collision with root package name */
    public int f12401c;

    /* renamed from: d, reason: collision with root package name */
    public d f12402d;

    public a(boolean z10) {
        this.f12399a = z10;
    }

    @Override // androidx.media3.datasource.a
    public final void m(i iVar) {
        iVar.getClass();
        ArrayList<i> arrayList = this.f12400b;
        if (!arrayList.contains(iVar)) {
            arrayList.add(iVar);
            this.f12401c++;
        }
    }

    public final void n(int i10) {
        d dVar = this.f12402d;
        int i11 = y.f11361a;
        for (int i12 = 0; i12 < this.f12401c; i12++) {
            this.f12400b.get(i12).e(dVar, this.f12399a, i10);
        }
    }

    public final void o() {
        d dVar = this.f12402d;
        int i10 = y.f11361a;
        for (int i11 = 0; i11 < this.f12401c; i11++) {
            this.f12400b.get(i11).b(dVar, this.f12399a);
        }
        this.f12402d = null;
    }

    public final void p(d dVar) {
        for (int i10 = 0; i10 < this.f12401c; i10++) {
            this.f12400b.get(i10).a();
        }
    }

    public final void q(d dVar) {
        this.f12402d = dVar;
        for (int i10 = 0; i10 < this.f12401c; i10++) {
            this.f12400b.get(i10).c(dVar, this.f12399a);
        }
    }
}
