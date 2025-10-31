package o6;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: LruBitmapPool.java */
/* loaded from: classes.dex */
public final class j implements d {

    /* renamed from: j, reason: collision with root package name */
    public static final Bitmap.Config f25607j = Bitmap.Config.ARGB_8888;

    /* renamed from: a, reason: collision with root package name */
    public final k f25608a;

    /* renamed from: b, reason: collision with root package name */
    public final Set<Bitmap.Config> f25609b;

    /* renamed from: c, reason: collision with root package name */
    public final a f25610c;

    /* renamed from: d, reason: collision with root package name */
    public final long f25611d;

    /* renamed from: e, reason: collision with root package name */
    public long f25612e;

    /* renamed from: f, reason: collision with root package name */
    public int f25613f;

    /* renamed from: g, reason: collision with root package name */
    public int f25614g;
    public int h;

    /* renamed from: i, reason: collision with root package name */
    public int f25615i;

    /* compiled from: LruBitmapPool.java */
    /* loaded from: classes.dex */
    public static final class a {
    }

    public j(long j10) {
        m mVar = new m();
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        hashSet.add(null);
        hashSet.remove(Bitmap.Config.HARDWARE);
        Set<Bitmap.Config> unmodifiableSet = Collections.unmodifiableSet(hashSet);
        this.f25611d = j10;
        this.f25608a = mVar;
        this.f25609b = unmodifiableSet;
        this.f25610c = new a();
    }

    @Override // o6.d
    public final void a(int i10) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i10);
        }
        if (i10 < 40 && i10 < 20) {
            if (i10 >= 20 || i10 == 15) {
                h(this.f25611d / 2);
                return;
            }
            return;
        }
        b();
    }

    @Override // o6.d
    public final void b() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        h(0L);
    }

    @Override // o6.d
    @NonNull
    public final Bitmap c(int i10, int i11, Bitmap.Config config) {
        Bitmap g4 = g(i10, i11, config);
        if (g4 == null) {
            if (config == null) {
                config = f25607j;
            }
            return Bitmap.createBitmap(i10, i11, config);
        }
        return g4;
    }

    @Override // o6.d
    public final synchronized void d(Bitmap bitmap) {
        try {
            if (bitmap != null) {
                if (!bitmap.isRecycled()) {
                    if (bitmap.isMutable()) {
                        ((m) this.f25608a).getClass();
                        if (h7.k.c(bitmap) <= this.f25611d && this.f25609b.contains(bitmap.getConfig())) {
                            ((m) this.f25608a).getClass();
                            int c10 = h7.k.c(bitmap);
                            ((m) this.f25608a).f(bitmap);
                            this.f25610c.getClass();
                            this.h++;
                            this.f25612e += c10;
                            if (Log.isLoggable("LruBitmapPool", 2)) {
                                Log.v("LruBitmapPool", "Put bitmap in pool=" + ((m) this.f25608a).e(bitmap));
                            }
                            if (Log.isLoggable("LruBitmapPool", 2)) {
                                f();
                            }
                            h(this.f25611d);
                            return;
                        }
                    }
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + ((m) this.f25608a).e(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f25609b.contains(bitmap.getConfig()));
                    }
                    bitmap.recycle();
                    return;
                }
                throw new IllegalStateException("Cannot pool recycled bitmap");
            }
            throw new NullPointerException("Bitmap must not be null");
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // o6.d
    @NonNull
    public final Bitmap e(int i10, int i11, Bitmap.Config config) {
        Bitmap g4 = g(i10, i11, config);
        if (g4 != null) {
            g4.eraseColor(0);
            return g4;
        }
        if (config == null) {
            config = f25607j;
        }
        return Bitmap.createBitmap(i10, i11, config);
    }

    public final void f() {
        Log.v("LruBitmapPool", "Hits=" + this.f25613f + ", misses=" + this.f25614g + ", puts=" + this.h + ", evictions=" + this.f25615i + ", currentSize=" + this.f25612e + ", maxSize=" + this.f25611d + "\nStrategy=" + this.f25608a);
    }

    public final synchronized Bitmap g(int i10, int i11, Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap b9;
        try {
            if (config != Bitmap.Config.HARDWARE) {
                k kVar = this.f25608a;
                if (config != null) {
                    config2 = config;
                } else {
                    config2 = f25607j;
                }
                b9 = ((m) kVar).b(i10, i11, config2);
                if (b9 == null) {
                    if (Log.isLoggable("LruBitmapPool", 3)) {
                        StringBuilder sb2 = new StringBuilder("Missing bitmap=");
                        ((m) this.f25608a).getClass();
                        sb2.append(m.c(h7.k.b(i10, i11, config), config));
                        Log.d("LruBitmapPool", sb2.toString());
                    }
                    this.f25614g++;
                } else {
                    this.f25613f++;
                    long j10 = this.f25612e;
                    ((m) this.f25608a).getClass();
                    this.f25612e = j10 - h7.k.c(b9);
                    this.f25610c.getClass();
                    b9.setHasAlpha(true);
                    b9.setPremultiplied(true);
                }
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    StringBuilder sb3 = new StringBuilder("Get bitmap=");
                    ((m) this.f25608a).getClass();
                    sb3.append(m.c(h7.k.b(i10, i11, config), config));
                    Log.v("LruBitmapPool", sb3.toString());
                }
                if (Log.isLoggable("LruBitmapPool", 2)) {
                    f();
                }
            } else {
                throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return b9;
    }

    public final synchronized void h(long j10) {
        while (this.f25612e > j10) {
            m mVar = (m) this.f25608a;
            Bitmap c10 = mVar.f25621b.c();
            if (c10 != null) {
                mVar.a(Integer.valueOf(h7.k.c(c10)), c10);
            }
            if (c10 == null) {
                if (Log.isLoggable("LruBitmapPool", 5)) {
                    Log.w("LruBitmapPool", "Size mismatch, resetting");
                    f();
                }
                this.f25612e = 0L;
                return;
            }
            this.f25610c.getClass();
            long j11 = this.f25612e;
            ((m) this.f25608a).getClass();
            this.f25612e = j11 - h7.k.c(c10);
            this.f25615i++;
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "Evicting bitmap=" + ((m) this.f25608a).e(c10));
            }
            if (Log.isLoggable("LruBitmapPool", 2)) {
                f();
            }
            c10.recycle();
        }
    }
}
