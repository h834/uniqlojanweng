package mi;

import yb.q3;

/* compiled from: DetectionResultRowIndicatorColumn.java */
/* loaded from: classes2.dex */
public final class f extends q3 {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f23221d;

    public f(c cVar, boolean z10) {
        super(cVar);
        this.f23221d = z10;
    }

    public final a l() {
        d[] dVarArr = (d[]) this.f37226c;
        b bVar = new b();
        b bVar2 = new b();
        b bVar3 = new b();
        b bVar4 = new b();
        for (d dVar : dVarArr) {
            if (dVar != null) {
                int i10 = dVar.f23215d;
                int i11 = (dVar.f23214c / 3) + ((i10 / 30) * 3);
                dVar.f23216e = i11;
                int i12 = i10 % 30;
                if (!this.f23221d) {
                    i11 += 2;
                }
                int i13 = i11 % 3;
                if (i13 != 0) {
                    if (i13 != 1) {
                        if (i13 == 2) {
                            bVar.b(i12 + 1);
                        }
                    } else {
                        bVar4.b(i12 / 3);
                        bVar3.b(i12 % 3);
                    }
                } else {
                    bVar2.b((i12 * 3) + 1);
                }
            }
        }
        if (bVar.a().length != 0 && bVar2.a().length != 0 && bVar3.a().length != 0 && bVar4.a().length != 0 && bVar.a()[0] > 0 && bVar2.a()[0] + bVar3.a()[0] >= 3 && bVar2.a()[0] + bVar3.a()[0] <= 90) {
            a aVar = new a(bVar.a()[0], bVar2.a()[0], bVar3.a()[0], bVar4.a()[0]);
            m(dVarArr, aVar);
            return aVar;
        }
        return null;
    }

    public final void m(d[] dVarArr, a aVar) {
        for (int i10 = 0; i10 < dVarArr.length; i10++) {
            d dVar = dVarArr[i10];
            if (dVar != null) {
                int i11 = dVar.f23215d % 30;
                int i12 = dVar.f23216e;
                if (i12 > aVar.f23202e) {
                    dVarArr[i10] = null;
                } else {
                    if (!this.f23221d) {
                        i12 += 2;
                    }
                    int i13 = i12 % 3;
                    if (i13 != 0) {
                        if (i13 != 1) {
                            if (i13 == 2 && i11 + 1 != aVar.f23198a) {
                                dVarArr[i10] = null;
                            }
                        } else if (i11 / 3 != aVar.f23199b || i11 % 3 != aVar.f23201d) {
                            dVarArr[i10] = null;
                        }
                    } else if ((i11 * 3) + 1 != aVar.f23200c) {
                        dVarArr[i10] = null;
                    }
                }
            }
        }
    }

    @Override // yb.q3
    public final String toString() {
        return "IsLeft: " + this.f23221d + '\n' + super.toString();
    }
}
