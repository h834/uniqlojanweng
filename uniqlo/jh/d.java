package jh;

/* compiled from: Gson.java */
/* loaded from: classes2.dex */
public final class d extends w<Number> {
    @Override // jh.w
    public final Number a(ph.a aVar) {
        if (aVar.O0() == ph.b.NULL) {
            aVar.K0();
            return null;
        }
        return Double.valueOf(aVar.B0());
    }

    @Override // jh.w
    public final void b(ph.c cVar, Number number) {
        Number number2 = number;
        if (number2 == null) {
            cVar.m0();
            return;
        }
        double doubleValue = number2.doubleValue();
        h.a(doubleValue);
        cVar.t0(doubleValue);
    }
}
