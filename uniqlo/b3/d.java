package b3;

import androidx.media3.common.ParserException;
import b3.a0;
import java.util.ArrayList;
import java.util.List;

/* compiled from: AvcConfig.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final List<byte[]> f6434a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6435b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6436c;

    /* renamed from: d, reason: collision with root package name */
    public final int f6437d;

    /* renamed from: e, reason: collision with root package name */
    public final float f6438e;

    /* renamed from: f, reason: collision with root package name */
    public final String f6439f;

    public d(ArrayList arrayList, int i10, int i11, int i12, float f10, String str) {
        this.f6434a = arrayList;
        this.f6435b = i10;
        this.f6436c = i11;
        this.f6437d = i12;
        this.f6438e = f10;
        this.f6439f = str;
    }

    public static d a(d2.q qVar) {
        byte[] bArr;
        int i10;
        int i11;
        float f10;
        String str;
        try {
            qVar.H(4);
            int v4 = (qVar.v() & 3) + 1;
            if (v4 != 3) {
                ArrayList arrayList = new ArrayList();
                int v10 = qVar.v() & 31;
                int i12 = 0;
                while (true) {
                    bArr = aj.t.f1117c;
                    if (i12 >= v10) {
                        break;
                    }
                    int A = qVar.A();
                    int i13 = qVar.f11344b;
                    qVar.H(A);
                    byte[] bArr2 = qVar.f11343a;
                    byte[] bArr3 = new byte[A + 4];
                    System.arraycopy(bArr, 0, bArr3, 0, 4);
                    System.arraycopy(bArr2, i13, bArr3, 4, A);
                    arrayList.add(bArr3);
                    i12++;
                }
                int v11 = qVar.v();
                for (int i14 = 0; i14 < v11; i14++) {
                    int A2 = qVar.A();
                    int i15 = qVar.f11344b;
                    qVar.H(A2);
                    byte[] bArr4 = qVar.f11343a;
                    byte[] bArr5 = new byte[A2 + 4];
                    System.arraycopy(bArr, 0, bArr5, 0, 4);
                    System.arraycopy(bArr4, i15, bArr5, 4, A2);
                    arrayList.add(bArr5);
                }
                if (v10 > 0) {
                    a0.c d5 = a0.d((byte[]) arrayList.get(0), v4, ((byte[]) arrayList.get(0)).length);
                    int i16 = d5.f6411e;
                    int i17 = d5.f6412f;
                    float f11 = d5.f6413g;
                    str = aj.t.i(d5.f6407a, d5.f6408b, d5.f6409c);
                    i10 = i16;
                    i11 = i17;
                    f10 = f11;
                } else {
                    i10 = -1;
                    i11 = -1;
                    f10 = 1.0f;
                    str = null;
                }
                return new d(arrayList, v4, i10, i11, f10, str);
            }
            throw new IllegalStateException();
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw ParserException.a("Error parsing AVC config", e10);
        }
    }
}
