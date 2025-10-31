package y6;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import k6.k;
import n6.l;

/* compiled from: GifFrameLoader.java */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final j6.a f36684a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f36685b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f36686c;

    /* renamed from: d, reason: collision with root package name */
    public final com.bumptech.glide.j f36687d;

    /* renamed from: e, reason: collision with root package name */
    public final o6.d f36688e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f36689f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f36690g;
    public com.bumptech.glide.i<Bitmap> h;

    /* renamed from: i, reason: collision with root package name */
    public a f36691i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f36692j;

    /* renamed from: k, reason: collision with root package name */
    public a f36693k;

    /* renamed from: l, reason: collision with root package name */
    public Bitmap f36694l;

    /* renamed from: m, reason: collision with root package name */
    public k<Bitmap> f36695m;

    /* renamed from: n, reason: collision with root package name */
    public a f36696n;

    /* renamed from: o, reason: collision with root package name */
    public int f36697o;

    /* renamed from: p, reason: collision with root package name */
    public int f36698p;

    /* renamed from: q, reason: collision with root package name */
    public int f36699q;

    /* compiled from: GifFrameLoader.java */
    /* loaded from: classes.dex */
    public static class a extends e7.c<Bitmap> {

        /* renamed from: d, reason: collision with root package name */
        public final Handler f36700d;

        /* renamed from: e, reason: collision with root package name */
        public final int f36701e;

        /* renamed from: f, reason: collision with root package name */
        public final long f36702f;

        /* renamed from: i, reason: collision with root package name */
        public Bitmap f36703i;

        public a(Handler handler, int i10, long j10) {
            this.f36700d = handler;
            this.f36701e = i10;
            this.f36702f = j10;
        }

        @Override // e7.h
        public final void d(@NonNull Object obj, f7.b bVar) {
            this.f36703i = (Bitmap) obj;
            Handler handler = this.f36700d;
            handler.sendMessageAtTime(handler.obtainMessage(1, this), this.f36702f);
        }

        @Override // e7.h
        public final void j(Drawable drawable) {
            this.f36703i = null;
        }
    }

    /* compiled from: GifFrameLoader.java */
    /* loaded from: classes.dex */
    public interface b {
        void a();
    }

    /* compiled from: GifFrameLoader.java */
    /* loaded from: classes.dex */
    public class c implements Handler.Callback {
        public c() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i10 = message.what;
            g gVar = g.this;
            if (i10 == 1) {
                gVar.b((a) message.obj);
                return true;
            }
            if (i10 == 2) {
                gVar.f36687d.o((a) message.obj);
                return false;
            }
            return false;
        }
    }

    public g(com.bumptech.glide.c cVar, j6.e eVar, int i10, int i11, t6.a aVar, Bitmap bitmap) {
        o6.d dVar = cVar.f7864a;
        com.bumptech.glide.f fVar = cVar.f7866c;
        Context baseContext = fVar.getBaseContext();
        com.bumptech.glide.j e10 = com.bumptech.glide.c.c(baseContext).e(baseContext);
        Context baseContext2 = fVar.getBaseContext();
        com.bumptech.glide.i<Bitmap> b9 = com.bumptech.glide.c.c(baseContext2).e(baseContext2).m().b(((d7.e) new d7.e().f(l.f24182b).F()).z(true).s(i10, i11));
        this.f36686c = new ArrayList();
        this.f36687d = e10;
        Handler handler = new Handler(Looper.getMainLooper(), new c());
        this.f36688e = dVar;
        this.f36685b = handler;
        this.h = b9;
        this.f36684a = eVar;
        c(aVar, bitmap);
    }

    public final void a() {
        if (this.f36689f && !this.f36690g) {
            a aVar = this.f36696n;
            if (aVar != null) {
                this.f36696n = null;
                b(aVar);
                return;
            }
            this.f36690g = true;
            j6.a aVar2 = this.f36684a;
            long uptimeMillis = SystemClock.uptimeMillis() + aVar2.e();
            aVar2.c();
            this.f36693k = new a(this.f36685b, aVar2.f(), uptimeMillis);
            this.h.b(new d7.e().y(new g7.d(Double.valueOf(Math.random())))).M(aVar2).K(this.f36693k);
        }
    }

    public final void b(a aVar) {
        this.f36690g = false;
        boolean z10 = this.f36692j;
        Handler handler = this.f36685b;
        if (z10) {
            handler.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f36689f) {
            this.f36696n = aVar;
            return;
        }
        if (aVar.f36703i != null) {
            Bitmap bitmap = this.f36694l;
            if (bitmap != null) {
                this.f36688e.d(bitmap);
                this.f36694l = null;
            }
            a aVar2 = this.f36691i;
            this.f36691i = aVar;
            ArrayList arrayList = this.f36686c;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                } else {
                    ((b) arrayList.get(size)).a();
                }
            }
            if (aVar2 != null) {
                handler.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        a();
    }

    public final void c(k<Bitmap> kVar, Bitmap bitmap) {
        h7.j.b(kVar);
        this.f36695m = kVar;
        h7.j.b(bitmap);
        this.f36694l = bitmap;
        this.h = this.h.b(new d7.e().B(kVar, true));
        this.f36697o = h7.k.c(bitmap);
        this.f36698p = bitmap.getWidth();
        this.f36699q = bitmap.getHeight();
    }
}
