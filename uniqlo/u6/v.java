package u6;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import u6.k;
import u6.q;

/* compiled from: StreamBitmapDecoder.java */
/* loaded from: classes.dex */
public final class v implements k6.i<InputStream, Bitmap> {

    /* renamed from: a, reason: collision with root package name */
    public final k f32221a;

    /* renamed from: b, reason: collision with root package name */
    public final o6.b f32222b;

    /* compiled from: StreamBitmapDecoder.java */
    /* loaded from: classes.dex */
    public static class a implements k.b {

        /* renamed from: a, reason: collision with root package name */
        public final t f32223a;

        /* renamed from: b, reason: collision with root package name */
        public final h7.d f32224b;

        public a(t tVar, h7.d dVar) {
            this.f32223a = tVar;
            this.f32224b = dVar;
        }

        @Override // u6.k.b
        public final void a(Bitmap bitmap, o6.d dVar) {
            IOException iOException = this.f32224b.f15603b;
            if (iOException != null) {
                if (bitmap != null) {
                    dVar.d(bitmap);
                    throw iOException;
                }
                throw iOException;
            }
        }

        @Override // u6.k.b
        public final void b() {
            t tVar = this.f32223a;
            synchronized (tVar) {
                tVar.f32215c = tVar.f32213a.length;
            }
        }
    }

    public v(k kVar, o6.b bVar) {
        this.f32221a = kVar;
        this.f32222b = bVar;
    }

    @Override // k6.i
    public final boolean a(@NonNull InputStream inputStream, @NonNull k6.g gVar) {
        this.f32221a.getClass();
        return true;
    }

    @Override // k6.i
    public final n6.v<Bitmap> b(@NonNull InputStream inputStream, int i10, int i11, @NonNull k6.g gVar) {
        t tVar;
        boolean z10;
        h7.d dVar;
        InputStream inputStream2 = inputStream;
        if (inputStream2 instanceof t) {
            z10 = false;
            tVar = (t) inputStream2;
        } else {
            tVar = new t(inputStream2, this.f32222b);
            z10 = true;
        }
        ArrayDeque arrayDeque = h7.d.f15601c;
        synchronized (arrayDeque) {
            dVar = (h7.d) arrayDeque.poll();
        }
        if (dVar == null) {
            dVar = new h7.d();
        }
        h7.d dVar2 = dVar;
        dVar2.f15602a = tVar;
        h7.h hVar = new h7.h(dVar2);
        a aVar = new a(tVar, dVar2);
        try {
            k kVar = this.f32221a;
            d a10 = kVar.a(new q.a(kVar.f32191c, hVar, kVar.f32192d), i10, i11, gVar, aVar);
            dVar2.f15603b = null;
            dVar2.f15602a = null;
            synchronized (arrayDeque) {
                arrayDeque.offer(dVar2);
            }
            if (z10) {
                tVar.h();
            }
            return a10;
        } catch (Throwable th2) {
            dVar2.f15603b = null;
            dVar2.f15602a = null;
            ArrayDeque arrayDeque2 = h7.d.f15601c;
            synchronized (arrayDeque2) {
                arrayDeque2.offer(dVar2);
                if (z10) {
                    tVar.h();
                }
                throw th2;
            }
        }
    }
}
