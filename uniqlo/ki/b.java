package ki;

/* compiled from: AI01320xDecoder.java */
/* loaded from: classes2.dex */
public final class b extends f {
    public b(zh.a aVar) {
        super(aVar);
    }

    @Override // ki.i
    public final void d(int i10, StringBuilder sb2) {
        if (i10 < 10000) {
            sb2.append("(3202)");
        } else {
            sb2.append("(3203)");
        }
    }

    @Override // ki.i
    public final int e(int i10) {
        if (i10 < 10000) {
            return i10;
        }
        return i10 - 10000;
    }
}
