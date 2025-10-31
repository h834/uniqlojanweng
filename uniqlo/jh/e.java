package jh;

/* compiled from: Gson.java */
/* loaded from: classes2.dex */
public final class e extends w<Number> {
    @Override // jh.w
    public final Number a(ph.a aVar) {
        if (aVar.O0() == ph.b.NULL) {
            aVar.K0();
            return null;
        }
        return Float.valueOf((float) aVar.B0());
    }

    @Override // jh.w
    public final void b(ph.c cVar, Number number) {
        Number number2 = number;
        if (number2 == null) {
            cVar.m0();
            return;
        }
        float floatValue = number2.floatValue();
        h.a(floatValue);
        if (!(number2 instanceof Float)) {
            number2 = Float.valueOf(floatValue);
        }
        cVar.B0(number2);
    }
}
