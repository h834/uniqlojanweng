package u2;

import d2.y;
import java.util.Arrays;
import mp.t;
import n2.g;

/* compiled from: DataChunk.java */
/* loaded from: classes.dex */
public abstract class k extends e {

    /* renamed from: j, reason: collision with root package name */
    public byte[] f32029j;

    /* renamed from: k, reason: collision with root package name */
    public volatile boolean f32030k;

    public k(androidx.media3.datasource.a aVar, e2.d dVar, androidx.media3.common.i iVar, int i10, Object obj, byte[] bArr) {
        super(aVar, dVar, 3, iVar, i10, obj, -9223372036854775807L, -9223372036854775807L);
        k kVar;
        byte[] bArr2;
        if (bArr == null) {
            bArr2 = y.f11366f;
            kVar = this;
        } else {
            kVar = this;
            bArr2 = bArr;
        }
        kVar.f32029j = bArr2;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.d
    public final void a() {
        try {
            this.f31998i.a(this.f31992b);
            int i10 = 0;
            int i11 = 0;
            while (i10 != -1 && !this.f32030k) {
                byte[] bArr = this.f32029j;
                if (bArr.length < i11 + 16384) {
                    this.f32029j = Arrays.copyOf(bArr, bArr.length + 16384);
                }
                i10 = this.f31998i.read(this.f32029j, i11, 16384);
                if (i10 != -1) {
                    i11 += i10;
                }
            }
            if (!this.f32030k) {
                ((g.a) this).f23870l = Arrays.copyOf(this.f32029j, i11);
            }
        } finally {
            t.i(this.f31998i);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.d
    public final void b() {
        this.f32030k = true;
    }
}
