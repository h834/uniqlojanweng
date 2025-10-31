package p6;

import android.util.Log;
import i6.a;
import java.io.File;
import java.io.IOException;
import p6.b;

/* compiled from: DiskLruCacheWrapper.java */
/* loaded from: classes.dex */
public final class d implements a {

    /* renamed from: b, reason: collision with root package name */
    public final File f27121b;

    /* renamed from: c, reason: collision with root package name */
    public final long f27122c;

    /* renamed from: e, reason: collision with root package name */
    public i6.a f27124e;

    /* renamed from: d, reason: collision with root package name */
    public final b f27123d = new b();

    /* renamed from: a, reason: collision with root package name */
    public final j f27120a = new j();

    @Deprecated
    public d(File file, long j10) {
        this.f27121b = file;
        this.f27122c = j10;
    }

    @Override // p6.a
    public final void a(k6.e eVar, n6.g gVar) {
        b.a aVar;
        i6.a aVar2;
        boolean z10;
        String a10 = this.f27120a.a(eVar);
        b bVar = this.f27123d;
        synchronized (bVar) {
            aVar = (b.a) bVar.f27113a.get(a10);
            if (aVar == null) {
                b.C0361b c0361b = bVar.f27114b;
                synchronized (c0361b.f27117a) {
                    aVar = (b.a) c0361b.f27117a.poll();
                }
                if (aVar == null) {
                    aVar = new b.a();
                }
                bVar.f27113a.put(a10, aVar);
            }
            aVar.f27116b++;
        }
        aVar.f27115a.lock();
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + a10 + " for for Key: " + eVar);
            }
            try {
                synchronized (this) {
                    if (this.f27124e == null) {
                        this.f27124e = i6.a.i0(this.f27121b, this.f27122c);
                    }
                    aVar2 = this.f27124e;
                }
                if (aVar2.e0(a10) == null) {
                    a.c M = aVar2.M(a10);
                    if (M != null) {
                        try {
                            if (gVar.f24128a.a(gVar.f24129b, M.b(), gVar.f24130c)) {
                                i6.a.a(i6.a.this, M, true);
                                M.f16918c = true;
                            }
                            if (!z10) {
                                try {
                                    M.a();
                                } catch (IOException unused) {
                                }
                            }
                        } finally {
                            if (!M.f16918c) {
                                try {
                                    M.a();
                                } catch (IOException unused2) {
                                }
                            }
                        }
                    } else {
                        throw new IllegalStateException("Had two simultaneous puts for: ".concat(a10));
                    }
                }
            } catch (IOException e10) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e10);
                }
            }
        } finally {
            this.f27123d.a(a10);
        }
    }

    @Override // p6.a
    public final File b(k6.e eVar) {
        i6.a aVar;
        String a10 = this.f27120a.a(eVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + a10 + " for for Key: " + eVar);
        }
        try {
            synchronized (this) {
                if (this.f27124e == null) {
                    this.f27124e = i6.a.i0(this.f27121b, this.f27122c);
                }
                aVar = this.f27124e;
            }
            a.e e0 = aVar.e0(a10);
            if (e0 != null) {
                return e0.f16927a[0];
            }
        } catch (IOException e10) {
            if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e10);
            }
        }
        return null;
    }
}
