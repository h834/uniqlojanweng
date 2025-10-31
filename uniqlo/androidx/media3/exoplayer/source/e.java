package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.exoplayer.source.m;
import java.util.List;
import java.util.Map;

/* compiled from: IcyDataSource.java */
/* loaded from: classes.dex */
public final class e implements androidx.media3.datasource.a {

    /* renamed from: a, reason: collision with root package name */
    public final androidx.media3.datasource.a f5036a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5037b;

    /* renamed from: c, reason: collision with root package name */
    public final a f5038c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f5039d;

    /* renamed from: e, reason: collision with root package name */
    public int f5040e;

    /* compiled from: IcyDataSource.java */
    /* loaded from: classes.dex */
    public interface a {
    }

    public e(e2.h hVar, int i10, a aVar) {
        boolean z10;
        if (i10 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.c(z10);
        this.f5036a = hVar;
        this.f5037b = i10;
        this.f5038c = aVar;
        this.f5039d = new byte[1];
        this.f5040e = i10;
    }

    @Override // androidx.media3.datasource.a
    public final long a(e2.d dVar) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.media3.datasource.a
    public final Map<String, List<String>> b() {
        return this.f5036a.b();
    }

    @Override // androidx.media3.datasource.a
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.media3.datasource.a
    public final Uri getUri() {
        return this.f5036a.getUri();
    }

    @Override // androidx.media3.datasource.a
    public final void m(e2.i iVar) {
        iVar.getClass();
        this.f5036a.m(iVar);
    }

    @Override // a2.h
    public final int read(byte[] bArr, int i10, int i11) {
        long max;
        int i12 = this.f5040e;
        androidx.media3.datasource.a aVar = this.f5036a;
        if (i12 == 0) {
            byte[] bArr2 = this.f5039d;
            boolean z10 = false;
            if (aVar.read(bArr2, 0, 1) != -1) {
                int i13 = (bArr2[0] & 255) << 4;
                if (i13 != 0) {
                    byte[] bArr3 = new byte[i13];
                    int i14 = i13;
                    int i15 = 0;
                    while (i14 > 0) {
                        int read = aVar.read(bArr3, i15, i14);
                        if (read == -1) {
                            break;
                        }
                        i15 += read;
                        i14 -= read;
                    }
                    while (i13 > 0) {
                        int i16 = i13 - 1;
                        if (bArr3[i16] != 0) {
                            break;
                        }
                        i13 = i16;
                    }
                    if (i13 > 0) {
                        d2.q qVar = new d2.q(bArr3, i13);
                        m.a aVar2 = (m.a) this.f5038c;
                        if (!aVar2.f5108m) {
                            max = aVar2.f5105j;
                        } else {
                            Map<String, String> map = m.U;
                            max = Math.max(m.this.x(true), aVar2.f5105j);
                        }
                        int i17 = qVar.f11345c - qVar.f11344b;
                        p pVar = aVar2.f5107l;
                        pVar.getClass();
                        pVar.d(i17, qVar);
                        pVar.b(max, 1, i17, 0, null);
                        aVar2.f5108m = true;
                    }
                }
                z10 = true;
            }
            if (!z10) {
                return -1;
            }
            this.f5040e = this.f5037b;
        }
        int read2 = aVar.read(bArr, i10, Math.min(this.f5040e, i11));
        if (read2 != -1) {
            this.f5040e -= read2;
        }
        return read2;
    }
}
