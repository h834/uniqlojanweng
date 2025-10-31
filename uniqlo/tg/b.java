package tg;

import yg.g;

/* compiled from: FirebasePerfGaugeMetricValidator.java */
/* loaded from: classes2.dex */
public final class b extends e {

    /* renamed from: a, reason: collision with root package name */
    public final g f31693a;

    public b(g gVar) {
        this.f31693a = gVar;
    }

    @Override // tg.e
    public final boolean a() {
        g gVar = this.f31693a;
        if (gVar.P() && (gVar.L() > 0 || gVar.K() > 0 || (gVar.O() && gVar.N().K()))) {
            return true;
        }
        return false;
    }
}
