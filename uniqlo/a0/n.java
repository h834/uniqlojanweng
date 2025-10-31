package a0;

import a0.g;
import androidx.constraintlayout.widget.ConstraintLayout;
import b0.b;

/* compiled from: VirtualLayout.java */
/* loaded from: classes.dex */
public class n extends l {

    /* renamed from: u0, reason: collision with root package name */
    public int f113u0 = 0;

    /* renamed from: v0, reason: collision with root package name */
    public int f114v0 = 0;

    /* renamed from: w0, reason: collision with root package name */
    public int f115w0 = 0;

    /* renamed from: x0, reason: collision with root package name */
    public int f116x0 = 0;

    /* renamed from: y0, reason: collision with root package name */
    public int f117y0 = 0;

    /* renamed from: z0, reason: collision with root package name */
    public int f118z0 = 0;
    public boolean A0 = false;
    public int B0 = 0;
    public int C0 = 0;
    public final b.a D0 = new b.a();
    public b.InterfaceC0069b E0 = null;

    public final void T(g gVar, g.b bVar, int i10, g.b bVar2, int i11) {
        b.InterfaceC0069b interfaceC0069b;
        boolean z10;
        g gVar2;
        while (true) {
            interfaceC0069b = this.E0;
            if (interfaceC0069b != null || (gVar2 = this.W) == null) {
                break;
            } else {
                this.E0 = ((h) gVar2).f78w0;
            }
        }
        b.a aVar = this.D0;
        aVar.f6330a = bVar;
        aVar.f6331b = bVar2;
        aVar.f6332c = i10;
        aVar.f6333d = i11;
        ((ConstraintLayout.c) interfaceC0069b).b(gVar, aVar);
        gVar.O(aVar.f6334e);
        gVar.L(aVar.f6335f);
        gVar.F = aVar.h;
        int i12 = aVar.f6336g;
        gVar.f40d0 = i12;
        if (i12 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        gVar.F = z10;
    }

    @Override // a0.l, a0.k
    public final void a() {
        for (int i10 = 0; i10 < this.f111t0; i10++) {
            g gVar = this.f110s0[i10];
            if (gVar != null) {
                gVar.H = true;
            }
        }
    }

    public void S(int i10, int i11, int i12, int i13) {
    }
}
