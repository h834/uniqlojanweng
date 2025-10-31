package b3;

import b3.u;
import java.util.Arrays;

/* compiled from: FlacMetadataReader.java */
/* loaded from: classes.dex */
public final class s {
    public static u.a a(d2.q qVar) {
        qVar.H(1);
        int x10 = qVar.x();
        long j10 = qVar.f11344b + x10;
        int i10 = x10 / 18;
        long[] jArr = new long[i10];
        long[] jArr2 = new long[i10];
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                break;
            }
            long o10 = qVar.o();
            if (o10 == -1) {
                jArr = Arrays.copyOf(jArr, i11);
                jArr2 = Arrays.copyOf(jArr2, i11);
                break;
            }
            jArr[i11] = o10;
            jArr2[i11] = qVar.o();
            qVar.H(2);
            i11++;
        }
        qVar.H((int) (j10 - qVar.f11344b));
        return new u.a(jArr, jArr2);
    }
}
