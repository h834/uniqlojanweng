package i2;

import androidx.media3.common.t;
import androidx.media3.exoplayer.source.i;
import i2.b;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

/* compiled from: DefaultPlaybackSessionManager.java */
/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: g, reason: collision with root package name */
    public static final d0 f16799g = new d0();
    public static final Random h = new Random();

    /* renamed from: d, reason: collision with root package name */
    public h0 f16803d;

    /* renamed from: f, reason: collision with root package name */
    public String f16805f;

    /* renamed from: a, reason: collision with root package name */
    public final t.c f16800a = new t.c();

    /* renamed from: b, reason: collision with root package name */
    public final t.b f16801b = new t.b();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap<String, a> f16802c = new HashMap<>();

    /* renamed from: e, reason: collision with root package name */
    public androidx.media3.common.t f16804e = androidx.media3.common.t.f4207a;

    /* compiled from: DefaultPlaybackSessionManager.java */
    /* loaded from: classes.dex */
    public final class a {

        /* renamed from: a, reason: collision with root package name */
        public final String f16806a;

        /* renamed from: b, reason: collision with root package name */
        public int f16807b;

        /* renamed from: c, reason: collision with root package name */
        public long f16808c;

        /* renamed from: d, reason: collision with root package name */
        public final i.b f16809d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f16810e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f16811f;

        public a(String str, int i10, i.b bVar) {
            long j10;
            this.f16806a = str;
            this.f16807b = i10;
            if (bVar == null) {
                j10 = -1;
            } else {
                j10 = bVar.f159d;
            }
            this.f16808c = j10;
            if (bVar != null && bVar.a()) {
                this.f16809d = bVar;
            }
        }

        public final boolean a(b.a aVar) {
            i.b bVar = aVar.f16763d;
            if (bVar == null) {
                if (this.f16807b != aVar.f16762c) {
                    return true;
                }
                return false;
            }
            long j10 = this.f16808c;
            if (j10 == -1) {
                return false;
            }
            if (bVar.f159d > j10) {
                return true;
            }
            i.b bVar2 = this.f16809d;
            if (bVar2 == null) {
                return false;
            }
            androidx.media3.common.t tVar = aVar.f16761b;
            int b9 = tVar.b(bVar.f156a);
            int b10 = tVar.b(bVar2.f156a);
            if (bVar.f159d < bVar2.f159d || b9 < b10) {
                return false;
            }
            if (b9 > b10) {
                return true;
            }
            boolean a10 = bVar.a();
            int i10 = bVar2.f157b;
            if (a10) {
                int i11 = bVar.f157b;
                if (i11 > i10) {
                    return true;
                }
                if (i11 == i10) {
                    if (bVar.f158c > bVar2.f158c) {
                        return true;
                    }
                }
                return false;
            }
            int i12 = bVar.f160e;
            if (i12 == -1 || i12 > i10) {
                return true;
            }
            return false;
        }

        /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
        
            if (r0 < r8.o()) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean b(androidx.media3.common.t tVar, androidx.media3.common.t tVar2) {
            int i10 = this.f16807b;
            if (i10 < tVar.o()) {
                e0 e0Var = e0.this;
                tVar.m(i10, e0Var.f16800a);
                t.c cVar = e0Var.f16800a;
                for (int i11 = cVar.f4234w; i11 <= cVar.f4235x; i11++) {
                    int b9 = tVar2.b(tVar.l(i11));
                    if (b9 != -1) {
                        i10 = tVar2.f(b9, e0Var.f16801b, false).f4215c;
                        break;
                    }
                }
                i10 = -1;
            }
            this.f16807b = i10;
            if (i10 == -1) {
                return false;
            }
            i.b bVar = this.f16809d;
            if (bVar != null && tVar2.b(bVar.f156a) == -1) {
                return false;
            }
            return true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0039, code lost:
    
        if (r16 == r8.f16807b) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x005f, code lost:
    
        r10 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final a a(int i10, i.b bVar) {
        boolean z10;
        HashMap<String, a> hashMap = this.f16802c;
        Iterator<a> it = hashMap.values().iterator();
        a aVar = null;
        long j10 = Long.MAX_VALUE;
        while (it.hasNext()) {
            a next = it.next();
            if (next.f16808c == -1 && i10 == next.f16807b && bVar != null) {
                next.f16808c = bVar.f159d;
            }
            i.b bVar2 = next.f16809d;
            if (bVar != null) {
                long j11 = bVar.f159d;
                z10 = bVar2 != null ? false : false;
            }
            if (z10) {
                long j12 = next.f16808c;
                if (j12 != -1 && j12 >= j10) {
                    if (j12 == j10) {
                        int i11 = d2.y.f11361a;
                        if (aVar.f16809d != null && bVar2 != null) {
                            aVar = next;
                        }
                    }
                } else {
                    aVar = next;
                    j10 = j12;
                }
            }
        }
        if (aVar == null) {
            String str = (String) f16799g.get();
            a aVar2 = new a(str, i10, bVar);
            hashMap.put(str, aVar2);
            return aVar2;
        }
        return aVar;
    }

    public final void b(b.a aVar) {
        i.b bVar;
        if (aVar.f16761b.p()) {
            this.f16805f = null;
            return;
        }
        a aVar2 = this.f16802c.get(this.f16805f);
        int i10 = aVar.f16762c;
        i.b bVar2 = aVar.f16763d;
        this.f16805f = a(i10, bVar2).f16806a;
        c(aVar);
        if (bVar2 != null && bVar2.a()) {
            long j10 = bVar2.f159d;
            if (aVar2 == null || aVar2.f16808c != j10 || (bVar = aVar2.f16809d) == null || bVar.f157b != bVar2.f157b || bVar.f158c != bVar2.f158c) {
                a(i10, new i.b(j10, bVar2.f156a));
                this.f16803d.getClass();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0034, code lost:
    
        if (r1.f159d < r3) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void c(b.a aVar) {
        boolean z10;
        this.f16803d.getClass();
        if (aVar.f16761b.p()) {
            return;
        }
        a aVar2 = this.f16802c.get(this.f16805f);
        i.b bVar = aVar.f16763d;
        if (bVar != null && aVar2 != null) {
            long j10 = aVar2.f16808c;
            if (j10 == -1) {
                if (aVar2.f16807b != aVar.f16762c) {
                    z10 = true;
                }
                z10 = false;
            }
            if (z10) {
                return;
            }
        }
        a a10 = a(aVar.f16762c, bVar);
        if (this.f16805f == null) {
            this.f16805f = a10.f16806a;
        }
        i.b bVar2 = aVar.f16763d;
        if (bVar2 != null && bVar2.a()) {
            i.b bVar3 = aVar.f16763d;
            a a11 = a(aVar.f16762c, new i.b(bVar3.f156a, bVar3.f157b, bVar3.f159d));
            if (!a11.f16810e) {
                a11.f16810e = true;
                aVar.f16761b.g(aVar.f16763d.f156a, this.f16801b);
                Math.max(0L, d2.y.U(this.f16801b.d(aVar.f16763d.f157b)) + d2.y.U(this.f16801b.f4217e));
                this.f16803d.getClass();
            }
        }
        if (!a10.f16810e) {
            a10.f16810e = true;
            this.f16803d.getClass();
        }
        if (a10.f16806a.equals(this.f16805f) && !a10.f16811f) {
            a10.f16811f = true;
            ((g0) this.f16803d).m(aVar, a10.f16806a);
        }
    }
}
