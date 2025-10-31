package a0;

import java.util.ArrayList;

/* compiled from: HelperWidget.java */
/* loaded from: classes.dex */
public class l extends g implements k {

    /* renamed from: s0, reason: collision with root package name */
    public g[] f110s0 = new g[4];

    /* renamed from: t0, reason: collision with root package name */
    public int f111t0 = 0;

    public final void R(int i10, b0.o oVar, ArrayList arrayList) {
        for (int i11 = 0; i11 < this.f111t0; i11++) {
            g gVar = this.f110s0[i11];
            ArrayList<g> arrayList2 = oVar.f6369a;
            if (!arrayList2.contains(gVar)) {
                arrayList2.add(gVar);
            }
        }
        for (int i12 = 0; i12 < this.f111t0; i12++) {
            b0.i.a(this.f110s0[i12], i10, arrayList, oVar);
        }
    }

    @Override // a0.k
    public void a() {
    }
}
