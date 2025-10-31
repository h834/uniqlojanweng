package wh;

/* compiled from: BinaryShiftToken.java */
/* loaded from: classes2.dex */
public final class a extends f {

    /* renamed from: c, reason: collision with root package name */
    public final short f34248c;

    /* renamed from: d, reason: collision with root package name */
    public final short f34249d;

    public a(f fVar, int i10, int i11) {
        super(fVar);
        this.f34248c = (short) i10;
        this.f34249d = (short) i11;
    }

    @Override // wh.f
    public final void a(zh.a aVar, byte[] bArr) {
        int i10 = 0;
        while (true) {
            short s10 = this.f34249d;
            if (i10 < s10) {
                if (i10 == 0 || (i10 == 31 && s10 <= 62)) {
                    aVar.c(31, 5);
                    if (s10 > 62) {
                        aVar.c(s10 - 31, 16);
                    } else if (i10 == 0) {
                        aVar.c(Math.min((int) s10, 31), 5);
                    } else {
                        aVar.c(s10 - 31, 5);
                    }
                }
                aVar.c(bArr[this.f34248c + i10], 8);
                i10++;
            } else {
                return;
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("<");
        sb2.append((int) this.f34248c);
        sb2.append("::");
        sb2.append((r1 + this.f34249d) - 1);
        sb2.append('>');
        return sb2.toString();
    }
}
