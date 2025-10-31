package ri;

import com.google.zxing.FormatException;

/* compiled from: BitMatrixParser.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final zh.b f29690a;

    /* renamed from: b, reason: collision with root package name */
    public i f29691b;

    /* renamed from: c, reason: collision with root package name */
    public f f29692c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f29693d;

    public a(zh.b bVar) {
        int i10 = bVar.f38385b;
        if (i10 >= 21 && (i10 & 3) == 1) {
            this.f29690a = bVar;
            return;
        }
        throw FormatException.a();
    }

    public final int a(int i10, int i11, int i12) {
        boolean c10;
        boolean z10 = this.f29693d;
        zh.b bVar = this.f29690a;
        if (z10) {
            c10 = bVar.c(i11, i10);
        } else {
            c10 = bVar.c(i10, i11);
        }
        if (c10) {
            return (i12 << 1) | 1;
        }
        return i12 << 1;
    }

    public final f b() {
        f fVar = this.f29692c;
        if (fVar != null) {
            return fVar;
        }
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < 6; i12++) {
            i11 = a(i12, 8, i11);
        }
        int a10 = a(8, 7, a(8, 8, a(7, 8, i11)));
        for (int i13 = 5; i13 >= 0; i13--) {
            a10 = a(8, i13, a10);
        }
        int i14 = this.f29690a.f38385b;
        int i15 = i14 - 7;
        for (int i16 = i14 - 1; i16 >= i15; i16--) {
            i10 = a(8, i16, i10);
        }
        for (int i17 = i14 - 8; i17 < i14; i17++) {
            i10 = a(i17, 8, i10);
        }
        f a11 = f.a(a10, i10);
        if (a11 == null) {
            a11 = f.a(a10 ^ 21522, i10 ^ 21522);
        }
        this.f29692c = a11;
        if (a11 != null) {
            return a11;
        }
        throw FormatException.a();
    }

    public final i c() {
        i iVar = this.f29691b;
        if (iVar != null) {
            return iVar;
        }
        int i10 = this.f29690a.f38385b;
        int i11 = (i10 - 17) / 4;
        if (i11 <= 6) {
            return i.c(i11);
        }
        int i12 = i10 - 11;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 5; i15 >= 0; i15--) {
            for (int i16 = i10 - 9; i16 >= i12; i16--) {
                i14 = a(i16, i15, i14);
            }
        }
        i b9 = i.b(i14);
        if (b9 != null && (b9.f29704a * 4) + 17 == i10) {
            this.f29691b = b9;
            return b9;
        }
        for (int i17 = 5; i17 >= 0; i17--) {
            for (int i18 = i10 - 9; i18 >= i12; i18--) {
                i13 = a(i17, i18, i13);
            }
        }
        i b10 = i.b(i13);
        if (b10 != null && (b10.f29704a * 4) + 17 == i10) {
            this.f29691b = b10;
            return b10;
        }
        throw FormatException.a();
    }

    public final void d() {
        if (this.f29692c == null) {
            return;
        }
        c cVar = c.values()[this.f29692c.f29700b];
        zh.b bVar = this.f29690a;
        cVar.unmaskBitMatrix(bVar, bVar.f38385b);
    }
}
