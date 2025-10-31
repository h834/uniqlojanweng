package androidx.media3.extractor.flv;

import ag.x;
import androidx.media3.common.i;
import androidx.media3.extractor.flv.TagPayloadReader;
import b3.a0;
import b3.d;
import b3.f0;
import d2.q;

/* compiled from: VideoTagPayloadReader.java */
/* loaded from: classes.dex */
public final class b extends TagPayloadReader {

    /* renamed from: b, reason: collision with root package name */
    public final q f5241b;

    /* renamed from: c, reason: collision with root package name */
    public final q f5242c;

    /* renamed from: d, reason: collision with root package name */
    public int f5243d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f5244e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f5245f;

    /* renamed from: g, reason: collision with root package name */
    public int f5246g;

    public b(f0 f0Var) {
        super(f0Var);
        this.f5241b = new q(a0.f6390a);
        this.f5242c = new q(4);
    }

    public final boolean a(q qVar) {
        int v4 = qVar.v();
        int i10 = (v4 >> 4) & 15;
        int i11 = v4 & 15;
        if (i11 == 7) {
            this.f5246g = i10;
            if (i10 != 5) {
                return true;
            }
            return false;
        }
        throw new TagPayloadReader.UnsupportedFormatException(x.f("Video format not supported: ", i11));
    }

    public final boolean b(long j10, q qVar) {
        int i10;
        int v4 = qVar.v();
        byte[] bArr = qVar.f11343a;
        int i11 = qVar.f11344b;
        int i12 = i11 + 1;
        int i13 = (((bArr[i11] & 255) << 24) >> 8) | ((bArr[i12] & 255) << 8);
        qVar.f11344b = i12 + 1 + 1;
        long j11 = (((bArr[r4] & 255) | i13) * 1000) + j10;
        f0 f0Var = this.f5236a;
        if (v4 == 0 && !this.f5244e) {
            q qVar2 = new q(new byte[qVar.f11345c - qVar.f11344b]);
            qVar.d(qVar2.f11343a, 0, qVar.f11345c - qVar.f11344b);
            d a10 = d.a(qVar2);
            this.f5243d = a10.f6435b;
            i.a aVar = new i.a();
            aVar.f3988k = "video/avc";
            aVar.h = a10.f6439f;
            aVar.f3993p = a10.f6436c;
            aVar.f3994q = a10.f6437d;
            aVar.f3997t = a10.f6438e;
            aVar.f3990m = a10.f6434a;
            f0Var.c(new i(aVar));
            this.f5244e = true;
            return false;
        }
        if (v4 != 1 || !this.f5244e) {
            return false;
        }
        if (this.f5246g == 1) {
            i10 = 1;
        } else {
            i10 = 0;
        }
        if (!this.f5245f && i10 == 0) {
            return false;
        }
        q qVar3 = this.f5242c;
        byte[] bArr2 = qVar3.f11343a;
        bArr2[0] = 0;
        bArr2[1] = 0;
        bArr2[2] = 0;
        int i14 = 4 - this.f5243d;
        int i15 = 0;
        while (qVar.f11345c - qVar.f11344b > 0) {
            qVar.d(qVar3.f11343a, i14, this.f5243d);
            qVar3.G(0);
            int y10 = qVar3.y();
            q qVar4 = this.f5241b;
            qVar4.G(0);
            f0Var.a(4, qVar4);
            f0Var.a(y10, qVar);
            i15 = i15 + 4 + y10;
        }
        this.f5236a.b(j11, i10, i15, 0, null);
        this.f5245f = true;
        return true;
    }
}
