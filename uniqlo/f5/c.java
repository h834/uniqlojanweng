package f5;

import b6.g;
import com.google.zxing.FormatException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import yb.c1;
import yb.s5;
import yb.x5;

/* compiled from: FakeDrag.java */
/* loaded from: classes.dex */
public final class c implements c1 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f13590a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f13591b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f13592c;

    public /* synthetic */ c(Object obj, Object obj2, Object obj3) {
        this.f13590a = obj;
        this.f13591b = obj2;
        this.f13592c = obj3;
    }

    public final boolean a(int i10, int i11, int i12, int i13) {
        if (i10 < 0) {
            i10 += i12;
            i11 += 4 - ((i12 + 4) & 7);
        }
        if (i11 < 0) {
            i11 += i13;
            i10 += 4 - ((i13 + 4) & 7);
        }
        ((zh.b) this.f13591b).g(i11, i10);
        return ((zh.b) this.f13590a).c(i11, i10);
    }

    public final int b(int i10, int i11, int i12, int i13) {
        int i14 = i10 - 2;
        int i15 = i11 - 2;
        int i16 = (a(i14, i15, i12, i13) ? 1 : 0) << 1;
        int i17 = i11 - 1;
        if (a(i14, i17, i12, i13)) {
            i16 |= 1;
        }
        int i18 = i16 << 1;
        int i19 = i10 - 1;
        if (a(i19, i15, i12, i13)) {
            i18 |= 1;
        }
        int i20 = i18 << 1;
        if (a(i19, i17, i12, i13)) {
            i20 |= 1;
        }
        int i21 = i20 << 1;
        if (a(i19, i11, i12, i13)) {
            i21 |= 1;
        }
        int i22 = i21 << 1;
        if (a(i10, i15, i12, i13)) {
            i22 |= 1;
        }
        int i23 = i22 << 1;
        if (a(i10, i17, i12, i13)) {
            i23 |= 1;
        }
        int i24 = i23 << 1;
        if (a(i10, i11, i12, i13)) {
            return i24 | 1;
        }
        return i24;
    }

    @Override // yb.c1
    public final void c(String str, int i10, Throwable th2, byte[] bArr, Map map) {
        ((s5) this.f13592c).l((String) this.f13590a, i10, th2, bArr, (x5) this.f13591b);
    }

    public /* synthetic */ c(s5 s5Var, String str, x5 x5Var) {
        this.f13590a = str;
        this.f13591b = x5Var;
        this.f13592c = s5Var;
    }

    public c(List list) {
        this.f13592c = list;
        this.f13590a = new ArrayList(list.size());
        this.f13591b = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            ((List) this.f13590a).add(((g) list.get(i10)).f6606b.b());
            ((List) this.f13591b).add(((g) list.get(i10)).f6607c.b());
        }
    }

    public c(zh.b bVar) {
        int i10;
        int i11;
        int i12 = bVar.f38385b;
        if (i12 >= 8 && i12 <= 144 && (i10 = i12 & 1) == 0) {
            di.d[] dVarArr = di.d.h;
            if (i10 == 0) {
                int i13 = bVar.f38384a;
                if ((i13 & 1) == 0) {
                    for (di.d dVar : di.d.h) {
                        int i14 = dVar.f11967b;
                        if (i14 == i12 && (i11 = dVar.f11968c) == i13) {
                            this.f13592c = dVar;
                            if (i12 == i14) {
                                int i15 = dVar.f11969d;
                                int i16 = i14 / i15;
                                int i17 = dVar.f11970e;
                                int i18 = i11 / i17;
                                zh.b bVar2 = new zh.b(i18 * i17, i16 * i15);
                                for (int i19 = 0; i19 < i16; i19++) {
                                    int i20 = i19 * i15;
                                    for (int i21 = 0; i21 < i18; i21++) {
                                        int i22 = i21 * i17;
                                        for (int i23 = 0; i23 < i15; i23++) {
                                            int i24 = ((i15 + 2) * i19) + 1 + i23;
                                            int i25 = i20 + i23;
                                            for (int i26 = 0; i26 < i17; i26++) {
                                                if (bVar.c(((i17 + 2) * i21) + 1 + i26, i24)) {
                                                    bVar2.g(i22 + i26, i25);
                                                }
                                            }
                                        }
                                    }
                                }
                                this.f13590a = bVar2;
                                this.f13591b = new zh.b(bVar2.f38384a, bVar2.f38385b);
                                return;
                            }
                            throw new IllegalArgumentException("Dimension of bitMatrix must match the version size");
                        }
                    }
                    throw FormatException.a();
                }
            }
            throw FormatException.a();
        }
        throw FormatException.a();
    }
}
