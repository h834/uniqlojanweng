package g2;

import androidx.media3.decoder.DecoderException;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.extractor.text.SubtitleDecoderException;
import g2.e;
import java.util.ArrayDeque;

/* compiled from: SimpleDecoder.java */
/* loaded from: classes.dex */
public abstract class f<I extends DecoderInputBuffer, O extends e, E extends DecoderException> implements d<I, O, E> {

    /* renamed from: a, reason: collision with root package name */
    public final a f14559a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f14560b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayDeque<I> f14561c = new ArrayDeque<>();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayDeque<O> f14562d = new ArrayDeque<>();

    /* renamed from: e, reason: collision with root package name */
    public final I[] f14563e;

    /* renamed from: f, reason: collision with root package name */
    public final O[] f14564f;

    /* renamed from: g, reason: collision with root package name */
    public int f14565g;
    public int h;

    /* renamed from: i, reason: collision with root package name */
    public I f14566i;

    /* renamed from: j, reason: collision with root package name */
    public SubtitleDecoderException f14567j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f14568k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f14569l;

    /* compiled from: SimpleDecoder.java */
    /* loaded from: classes.dex */
    public class a extends Thread {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ f f14570a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(u3.c cVar) {
            super("ExoPlayer:SimpleDecoder");
            this.f14570a = cVar;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            f fVar = this.f14570a;
            fVar.getClass();
            do {
                try {
                } catch (InterruptedException e10) {
                    throw new IllegalStateException(e10);
                }
            } while (fVar.g());
        }
    }

    public f(I[] iArr, O[] oArr) {
        this.f14563e = iArr;
        this.f14565g = iArr.length;
        for (int i10 = 0; i10 < this.f14565g; i10++) {
            this.f14563e[i10] = new u3.f();
        }
        this.f14564f = oArr;
        this.h = oArr.length;
        for (int i11 = 0; i11 < this.h; i11++) {
            this.f14564f[i11] = new u3.b((u3.c) this);
        }
        a aVar = new a((u3.c) this);
        this.f14559a = aVar;
        aVar.start();
    }

    @Override // g2.d
    public final void a() {
        synchronized (this.f14560b) {
            this.f14569l = true;
            this.f14560b.notify();
        }
        try {
            this.f14559a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // g2.d
    public final void b(u3.f fVar) {
        boolean z10;
        synchronized (this.f14560b) {
            try {
                SubtitleDecoderException subtitleDecoderException = this.f14567j;
                if (subtitleDecoderException == null) {
                    boolean z11 = true;
                    if (fVar == this.f14566i) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    ac.g.c(z10);
                    this.f14561c.addLast(fVar);
                    if (this.f14561c.isEmpty() || this.h <= 0) {
                        z11 = false;
                    }
                    if (z11) {
                        this.f14560b.notify();
                    }
                    this.f14566i = null;
                } else {
                    throw subtitleDecoderException;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // g2.d
    public final Object d() {
        synchronized (this.f14560b) {
            try {
                SubtitleDecoderException subtitleDecoderException = this.f14567j;
                if (subtitleDecoderException == null) {
                    if (this.f14562d.isEmpty()) {
                        return null;
                    }
                    return this.f14562d.removeFirst();
                }
                throw subtitleDecoderException;
            } finally {
            }
        }
    }

    @Override // g2.d
    public final Object e() {
        boolean z10;
        I i10;
        synchronized (this.f14560b) {
            try {
                SubtitleDecoderException subtitleDecoderException = this.f14567j;
                if (subtitleDecoderException == null) {
                    if (this.f14566i == null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    ac.g.i(z10);
                    int i11 = this.f14565g;
                    if (i11 == 0) {
                        i10 = null;
                    } else {
                        I[] iArr = this.f14563e;
                        int i12 = i11 - 1;
                        this.f14565g = i12;
                        i10 = iArr[i12];
                    }
                    this.f14566i = i10;
                } else {
                    throw subtitleDecoderException;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i10;
    }

    public abstract SubtitleDecoderException f(DecoderInputBuffer decoderInputBuffer, e eVar, boolean z10);

    @Override // g2.d
    public final void flush() {
        synchronized (this.f14560b) {
            this.f14568k = true;
            I i10 = this.f14566i;
            if (i10 != null) {
                i10.n();
                int i11 = this.f14565g;
                this.f14565g = i11 + 1;
                this.f14563e[i11] = i10;
                this.f14566i = null;
            }
            while (!this.f14561c.isEmpty()) {
                I removeFirst = this.f14561c.removeFirst();
                removeFirst.n();
                int i12 = this.f14565g;
                this.f14565g = i12 + 1;
                this.f14563e[i12] = removeFirst;
            }
            while (!this.f14562d.isEmpty()) {
                this.f14562d.removeFirst().n();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0086 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g() {
        SubtitleDecoderException subtitleDecoderException;
        SubtitleDecoderException subtitleDecoderException2;
        boolean z10;
        synchronized (this.f14560b) {
            while (!this.f14569l) {
                try {
                    if (!this.f14561c.isEmpty() && this.h > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        break;
                    }
                    this.f14560b.wait();
                } finally {
                }
            }
            if (this.f14569l) {
                return false;
            }
            I removeFirst = this.f14561c.removeFirst();
            O[] oArr = this.f14564f;
            int i10 = this.h - 1;
            this.h = i10;
            O o10 = oArr[i10];
            boolean z11 = this.f14568k;
            this.f14568k = false;
            if (removeFirst.l(4)) {
                o10.j(4);
            } else {
                if (removeFirst.m()) {
                    o10.j(Integer.MIN_VALUE);
                }
                if (removeFirst.l(134217728)) {
                    o10.j(134217728);
                }
                try {
                    subtitleDecoderException2 = f(removeFirst, o10, z11);
                } catch (OutOfMemoryError e10) {
                    subtitleDecoderException = new SubtitleDecoderException("Unexpected decode error", e10);
                    subtitleDecoderException2 = subtitleDecoderException;
                    if (subtitleDecoderException2 != null) {
                    }
                    synchronized (this.f14560b) {
                    }
                } catch (RuntimeException e11) {
                    subtitleDecoderException = new SubtitleDecoderException("Unexpected decode error", e11);
                    subtitleDecoderException2 = subtitleDecoderException;
                    if (subtitleDecoderException2 != null) {
                    }
                    synchronized (this.f14560b) {
                    }
                }
                if (subtitleDecoderException2 != null) {
                    synchronized (this.f14560b) {
                        this.f14567j = subtitleDecoderException2;
                    }
                    return false;
                }
            }
            synchronized (this.f14560b) {
                if (this.f14568k) {
                    o10.n();
                } else if (o10.m()) {
                    o10.n();
                } else {
                    this.f14562d.addLast(o10);
                }
                removeFirst.n();
                int i11 = this.f14565g;
                this.f14565g = i11 + 1;
                this.f14563e[i11] = removeFirst;
            }
            return true;
        }
    }
}
