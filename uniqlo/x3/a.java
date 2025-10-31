package x3;

import android.graphics.Bitmap;
import c2.a;
import d2.q;
import d2.y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;
import u3.c;
import u3.d;

/* compiled from: PgsDecoder.java */
/* loaded from: classes.dex */
public final class a extends c {

    /* renamed from: m, reason: collision with root package name */
    public final q f35117m = new q();

    /* renamed from: n, reason: collision with root package name */
    public final q f35118n = new q();

    /* renamed from: o, reason: collision with root package name */
    public final C0509a f35119o = new C0509a();

    /* renamed from: p, reason: collision with root package name */
    public Inflater f35120p;

    /* compiled from: PgsDecoder.java */
    /* renamed from: x3.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0509a {

        /* renamed from: a, reason: collision with root package name */
        public final q f35121a = new q();

        /* renamed from: b, reason: collision with root package name */
        public final int[] f35122b = new int[256];

        /* renamed from: c, reason: collision with root package name */
        public boolean f35123c;

        /* renamed from: d, reason: collision with root package name */
        public int f35124d;

        /* renamed from: e, reason: collision with root package name */
        public int f35125e;

        /* renamed from: f, reason: collision with root package name */
        public int f35126f;

        /* renamed from: g, reason: collision with root package name */
        public int f35127g;
        public int h;

        /* renamed from: i, reason: collision with root package name */
        public int f35128i;
    }

    @Override // u3.c
    public final d h(byte[] bArr, int i10, boolean z10) {
        char c10;
        c2.a aVar;
        int i11;
        int i12;
        int v4;
        int i13;
        int i14;
        int x10;
        q qVar = this.f35117m;
        qVar.E(bArr, i10);
        int i15 = qVar.f11345c;
        int i16 = qVar.f11344b;
        char c11 = 255;
        if (i15 - i16 > 0 && (qVar.f11343a[i16] & 255) == 120) {
            if (this.f35120p == null) {
                this.f35120p = new Inflater();
            }
            Inflater inflater = this.f35120p;
            q qVar2 = this.f35118n;
            if (y.F(qVar, qVar2, inflater)) {
                qVar.E(qVar2.f11343a, qVar2.f11345c);
            }
        }
        C0509a c0509a = this.f35119o;
        int i17 = 0;
        c0509a.f35124d = 0;
        c0509a.f35125e = 0;
        c0509a.f35126f = 0;
        c0509a.f35127g = 0;
        c0509a.h = 0;
        c0509a.f35128i = 0;
        c0509a.f35121a.D(0);
        c0509a.f35123c = false;
        ArrayList arrayList = new ArrayList();
        while (true) {
            int i18 = qVar.f11345c;
            if (i18 - qVar.f11344b >= 3) {
                int v10 = qVar.v();
                int A = qVar.A();
                int i19 = qVar.f11344b + A;
                if (i19 > i18) {
                    qVar.G(i18);
                    c10 = c11;
                    aVar = null;
                } else {
                    int[] iArr = c0509a.f35122b;
                    q qVar3 = c0509a.f35121a;
                    if (v10 != 128) {
                        switch (v10) {
                            case 20:
                                if (A % 5 == 2) {
                                    qVar.H(2);
                                    Arrays.fill(iArr, i17);
                                    int i20 = A / 5;
                                    int i21 = i17;
                                    while (i21 < i20) {
                                        int v11 = qVar.v();
                                        int[] iArr2 = iArr;
                                        double v12 = qVar.v();
                                        double v13 = qVar.v() - 128;
                                        double v14 = qVar.v() - 128;
                                        iArr2[v11] = (y.h((int) ((v12 - (0.34414d * v14)) - (v13 * 0.71414d)), 0, 255) << 8) | (y.h((int) ((1.402d * v13) + v12), 0, 255) << 16) | (qVar.v() << 24) | y.h((int) ((v14 * 1.772d) + v12), 0, 255);
                                        i21++;
                                        iArr = iArr2;
                                        i20 = i20;
                                        c11 = 255;
                                    }
                                    c10 = c11;
                                    c0509a.f35123c = true;
                                    break;
                                }
                                break;
                            case 21:
                                if (A >= 4) {
                                    qVar.H(3);
                                    if ((128 & qVar.v()) != 0) {
                                        i14 = 1;
                                    } else {
                                        i14 = i17;
                                    }
                                    int i22 = A - 4;
                                    if (i14 != 0) {
                                        if (i22 >= 7 && (x10 = qVar.x()) >= 4) {
                                            c0509a.h = qVar.A();
                                            c0509a.f35128i = qVar.A();
                                            qVar3.D(x10 - 4);
                                            i22 -= 7;
                                        }
                                    }
                                    int i23 = qVar3.f11344b;
                                    int i24 = qVar3.f11345c;
                                    if (i23 < i24 && i22 > 0) {
                                        int min = Math.min(i22, i24 - i23);
                                        qVar.d(qVar3.f11343a, i23, min);
                                        qVar3.G(i23 + min);
                                        break;
                                    }
                                }
                                break;
                            case 22:
                                if (A >= 19) {
                                    c0509a.f35124d = qVar.A();
                                    c0509a.f35125e = qVar.A();
                                    qVar.H(11);
                                    c0509a.f35126f = qVar.A();
                                    c0509a.f35127g = qVar.A();
                                    break;
                                }
                                break;
                        }
                        c10 = c11;
                        aVar = null;
                    } else {
                        c10 = c11;
                        if (c0509a.f35124d != 0 && c0509a.f35125e != 0 && c0509a.h != 0 && c0509a.f35128i != 0 && (i11 = qVar3.f11345c) != 0 && qVar3.f11344b == i11 && c0509a.f35123c) {
                            qVar3.G(0);
                            int i25 = c0509a.h * c0509a.f35128i;
                            int[] iArr3 = new int[i25];
                            int i26 = 0;
                            while (i26 < i25) {
                                int v15 = qVar3.v();
                                if (v15 != 0) {
                                    i12 = i26 + 1;
                                    iArr3[i26] = iArr[v15];
                                } else {
                                    int v16 = qVar3.v();
                                    if (v16 != 0) {
                                        if ((v16 & 64) == 0) {
                                            v4 = v16 & 63;
                                        } else {
                                            v4 = ((v16 & 63) << 8) | qVar3.v();
                                        }
                                        if ((v16 & 128) == 0) {
                                            i13 = 0;
                                        } else {
                                            i13 = iArr[qVar3.v()];
                                        }
                                        i12 = v4 + i26;
                                        Arrays.fill(iArr3, i26, i12, i13);
                                    }
                                }
                                i26 = i12;
                            }
                            Bitmap createBitmap = Bitmap.createBitmap(iArr3, c0509a.h, c0509a.f35128i, Bitmap.Config.ARGB_8888);
                            a.C0081a c0081a = new a.C0081a();
                            c0081a.f7044b = createBitmap;
                            float f10 = c0509a.f35126f;
                            float f11 = c0509a.f35124d;
                            c0081a.h = f10 / f11;
                            c0081a.f7050i = 0;
                            float f12 = c0509a.f35127g;
                            float f13 = c0509a.f35125e;
                            c0081a.f7047e = f12 / f13;
                            c0081a.f7048f = 0;
                            c0081a.f7049g = 0;
                            c0081a.f7053l = c0509a.h / f11;
                            c0081a.f7054m = c0509a.f35128i / f13;
                            aVar = c0081a.a();
                        } else {
                            aVar = null;
                        }
                        c0509a.f35124d = 0;
                        c0509a.f35125e = 0;
                        c0509a.f35126f = 0;
                        c0509a.f35127g = 0;
                        c0509a.h = 0;
                        c0509a.f35128i = 0;
                        qVar3.D(0);
                        c0509a.f35123c = false;
                    }
                    qVar.G(i19);
                }
                if (aVar != null) {
                    arrayList.add(aVar);
                }
                c11 = c10;
                i17 = 0;
            } else {
                return new b(0, Collections.unmodifiableList(arrayList));
            }
        }
    }
}
