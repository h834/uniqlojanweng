package ri;

/* compiled from: ErrorCorrectionLevel.java */
/* loaded from: classes2.dex */
public enum e {
    L(1),
    M(0),
    Q(3),
    H(2);

    private static final e[] FOR_BITS;
    private final int bits;

    static {
        e eVar = L;
        e eVar2 = M;
        e eVar3 = Q;
        FOR_BITS = new e[]{eVar2, eVar, H, eVar3};
    }

    e(int i10) {
        this.bits = i10;
    }

    public static e forBits(int i10) {
        if (i10 >= 0) {
            e[] eVarArr = FOR_BITS;
            if (i10 < eVarArr.length) {
                return eVarArr[i10];
            }
        }
        throw new IllegalArgumentException();
    }

    public int getBits() {
        return this.bits;
    }
}
