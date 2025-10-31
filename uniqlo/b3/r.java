package b3;

/* compiled from: FlacFrameReader.java */
/* loaded from: classes.dex */
public final class r {

    /* compiled from: FlacFrameReader.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public long f6525a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0098, code lost:
    
        if (r7 == r18.f6533f) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a5, code lost:
    
        if ((r17.v() * com.facebook.stetho.websocket.CloseCodes.NORMAL_CLOSURE) == r3) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00b4, code lost:
    
        if (r4 == r3) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(d2.q qVar, u uVar, int i10, a aVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        long w10 = qVar.w();
        long j10 = w10 >>> 16;
        if (j10 != i10) {
            return false;
        }
        if ((j10 & 1) == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        int i11 = (int) ((w10 >> 12) & 15);
        int i12 = (int) ((w10 >> 8) & 15);
        int i13 = (int) (15 & (w10 >> 4));
        int i14 = (int) ((w10 >> 1) & 7);
        if ((w10 & 1) == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (i13 > 7 ? !(i13 > 10 || uVar.f6534g != 2) : i13 == uVar.f6534g - 1) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12) {
            if (i14 == 0 || i14 == uVar.f6535i) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (z13 && !z11) {
                try {
                    long B = qVar.B();
                    if (!z10) {
                        B *= uVar.f6529b;
                    }
                    aVar.f6525a = B;
                    z14 = true;
                } catch (NumberFormatException unused) {
                    z14 = false;
                }
                if (z14) {
                    int b9 = b(i11, qVar);
                    if (b9 != -1 && b9 <= uVar.f6529b) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    if (z15) {
                        int i15 = uVar.f6532e;
                        if (i12 != 0) {
                            if (i12 > 11) {
                                if (i12 != 12) {
                                    if (i12 <= 14) {
                                        int A = qVar.A();
                                        if (i12 == 14) {
                                            A *= 10;
                                        }
                                    }
                                    z16 = false;
                                }
                            }
                            if (z16) {
                                int v4 = qVar.v();
                                int i16 = qVar.f11344b;
                                byte[] bArr = qVar.f11343a;
                                int i17 = i16 - 1;
                                int i18 = d2.y.f11361a;
                                int i19 = 0;
                                for (int i20 = qVar.f11344b; i20 < i17; i20++) {
                                    i19 = d2.y.f11373n[i19 ^ (bArr[i20] & 255)];
                                }
                                if (v4 == i19) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                if (z17) {
                                    return true;
                                }
                            }
                        }
                        z16 = true;
                        if (z16) {
                        }
                    }
                }
            }
        }
        return false;
    }

    public static int b(int i10, d2.q qVar) {
        switch (i10) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i10 - 2);
            case 6:
                return qVar.v() + 1;
            case 7:
                return qVar.A() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i10 - 8);
            default:
                return -1;
        }
    }
}
