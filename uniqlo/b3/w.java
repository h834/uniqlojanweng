package b3;

import androidx.media3.common.ParserException;
import b3.a0;
import java.util.Collections;
import java.util.List;

/* compiled from: HevcConfig.java */
/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final List<byte[]> f6544a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6545b;

    /* renamed from: c, reason: collision with root package name */
    public final float f6546c;

    /* renamed from: d, reason: collision with root package name */
    public final int f6547d;

    /* renamed from: e, reason: collision with root package name */
    public final int f6548e;

    /* renamed from: f, reason: collision with root package name */
    public final int f6549f;

    /* renamed from: g, reason: collision with root package name */
    public final String f6550g;

    public w(List list, int i10, float f10, String str, int i11, int i12, int i13) {
        this.f6544a = list;
        this.f6545b = i10;
        this.f6546c = f10;
        this.f6550g = str;
        this.f6547d = i11;
        this.f6548e = i12;
        this.f6549f = i13;
    }

    public static w a(d2.q qVar) {
        List singletonList;
        int i10;
        int i11;
        try {
            qVar.H(21);
            int v4 = qVar.v() & 3;
            int v10 = qVar.v();
            int i12 = qVar.f11344b;
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < v10; i15++) {
                qVar.H(1);
                int A = qVar.A();
                for (int i16 = 0; i16 < A; i16++) {
                    int A2 = qVar.A();
                    i14 += A2 + 4;
                    qVar.H(A2);
                }
            }
            qVar.G(i12);
            byte[] bArr = new byte[i14];
            int i17 = -1;
            int i18 = -1;
            int i19 = -1;
            float f10 = 1.0f;
            String str = null;
            int i20 = 0;
            int i21 = 0;
            while (i20 < v10) {
                int v11 = qVar.v() & 63;
                int A3 = qVar.A();
                int i22 = i13;
                while (i22 < A3) {
                    int A4 = qVar.A();
                    int i23 = v10;
                    System.arraycopy(a0.f6390a, i13, bArr, i21, 4);
                    int i24 = i21 + 4;
                    System.arraycopy(qVar.f11343a, qVar.f11344b, bArr, i24, A4);
                    if (v11 == 33 && i22 == 0) {
                        a0.a c10 = a0.c(bArr, i24, i24 + A4);
                        i17 = c10.f6402j;
                        int i25 = c10.f6403k;
                        int i26 = c10.f6404l;
                        i18 = i25;
                        i10 = v11;
                        i11 = A3;
                        i19 = i26;
                        f10 = c10.f6401i;
                        str = aj.t.j(c10.f6394a, c10.f6395b, c10.f6396c, c10.f6397d, c10.f6398e, c10.f6399f);
                    } else {
                        i10 = v11;
                        i11 = A3;
                    }
                    i21 = i24 + A4;
                    qVar.H(A4);
                    i22++;
                    v10 = i23;
                    v11 = i10;
                    A3 = i11;
                    i13 = 0;
                }
                i20++;
                i13 = 0;
            }
            if (i14 == 0) {
                singletonList = Collections.emptyList();
            } else {
                singletonList = Collections.singletonList(bArr);
            }
            return new w(singletonList, v4 + 1, f10, str, i17, i18, i19);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw ParserException.a("Error parsing HEVC config", e10);
        }
    }
}
