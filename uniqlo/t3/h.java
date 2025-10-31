package t3;

import b3.d0;
import b3.f0;
import b3.o;
import b3.p;
import d2.q;
import t3.b;

/* compiled from: StreamReader.java */
/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: b, reason: collision with root package name */
    public f0 f31505b;

    /* renamed from: c, reason: collision with root package name */
    public p f31506c;

    /* renamed from: d, reason: collision with root package name */
    public f f31507d;

    /* renamed from: e, reason: collision with root package name */
    public long f31508e;

    /* renamed from: f, reason: collision with root package name */
    public long f31509f;

    /* renamed from: g, reason: collision with root package name */
    public long f31510g;
    public int h;

    /* renamed from: i, reason: collision with root package name */
    public int f31511i;

    /* renamed from: k, reason: collision with root package name */
    public long f31513k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f31514l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f31515m;

    /* renamed from: a, reason: collision with root package name */
    public final d f31504a = new d();

    /* renamed from: j, reason: collision with root package name */
    public a f31512j = new a();

    /* compiled from: StreamReader.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public androidx.media3.common.i f31516a;

        /* renamed from: b, reason: collision with root package name */
        public b.a f31517b;
    }

    public void a(long j10) {
        this.f31510g = j10;
    }

    public abstract long b(q qVar);

    public abstract boolean c(q qVar, long j10, a aVar);

    public void d(boolean z10) {
        if (z10) {
            this.f31512j = new a();
            this.f31509f = 0L;
            this.h = 0;
        } else {
            this.h = 1;
        }
        this.f31508e = -1L;
        this.f31510g = 0L;
    }

    /* compiled from: StreamReader.java */
    /* loaded from: classes.dex */
    public static final class b implements f {
        @Override // t3.f
        public final d0 a() {
            return new d0.b(-9223372036854775807L);
        }

        @Override // t3.f
        public final long b(o oVar) {
            return -1L;
        }

        @Override // t3.f
        public final void c(long j10) {
        }
    }
}
