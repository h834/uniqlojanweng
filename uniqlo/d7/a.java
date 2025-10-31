package d7;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.h;
import d7.a;
import h7.j;
import k6.k;
import n6.l;
import u6.i;
import u6.j;
import u6.m;
import u6.o;

/* compiled from: BaseRequestOptions.java */
/* loaded from: classes.dex */
public abstract class a<T extends a<T>> implements Cloneable {
    public boolean B;
    public Resources.Theme C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean H;

    /* renamed from: a, reason: collision with root package name */
    public int f11750a;

    /* renamed from: e, reason: collision with root package name */
    public Drawable f11754e;

    /* renamed from: f, reason: collision with root package name */
    public int f11755f;

    /* renamed from: i, reason: collision with root package name */
    public Drawable f11756i;

    /* renamed from: p, reason: collision with root package name */
    public int f11757p;
    public boolean u;

    /* renamed from: w, reason: collision with root package name */
    public Drawable f11763w;

    /* renamed from: x, reason: collision with root package name */
    public int f11764x;

    /* renamed from: b, reason: collision with root package name */
    public float f11751b = 1.0f;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public l f11752c = l.f24184d;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public h f11753d = h.NORMAL;

    /* renamed from: q, reason: collision with root package name */
    public boolean f11758q = true;

    /* renamed from: r, reason: collision with root package name */
    public int f11759r = -1;

    /* renamed from: s, reason: collision with root package name */
    public int f11760s = -1;

    /* renamed from: t, reason: collision with root package name */
    @NonNull
    public k6.e f11761t = g7.c.f14651b;

    /* renamed from: v, reason: collision with root package name */
    public boolean f11762v = true;

    /* renamed from: y, reason: collision with root package name */
    @NonNull
    public k6.g f11765y = new k6.g();

    /* renamed from: z, reason: collision with root package name */
    @NonNull
    public h7.b f11766z = new h7.b();

    @NonNull
    public Class<?> A = Object.class;
    public boolean G = true;

    public static boolean l(int i10, int i11) {
        if ((i10 & i11) != 0) {
            return true;
        }
        return false;
    }

    @NonNull
    public final <Y> T A(@NonNull Class<Y> cls, @NonNull k<Y> kVar, boolean z10) {
        if (this.D) {
            return (T) d().A(cls, kVar, z10);
        }
        j.b(kVar);
        this.f11766z.put(cls, kVar);
        int i10 = this.f11750a | 2048;
        this.f11762v = true;
        int i11 = i10 | 65536;
        this.f11750a = i11;
        this.G = false;
        if (z10) {
            this.f11750a = i11 | 131072;
            this.u = true;
        }
        w();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public final T B(@NonNull k<Bitmap> kVar, boolean z10) {
        if (this.D) {
            return (T) d().B(kVar, z10);
        }
        m mVar = new m(kVar, z10);
        A(Bitmap.class, kVar, z10);
        A(Drawable.class, mVar, z10);
        A(BitmapDrawable.class, mVar, z10);
        A(y6.c.class, new y6.f(kVar), z10);
        w();
        return this;
    }

    @NonNull
    public a D(@NonNull i iVar) {
        return B(iVar, true);
    }

    @NonNull
    public final a E(@NonNull j.c cVar, @NonNull i iVar) {
        if (this.D) {
            return d().E(cVar, iVar);
        }
        g(cVar);
        return D(iVar);
    }

    @NonNull
    public a F() {
        if (this.D) {
            return d().F();
        }
        this.H = true;
        this.f11750a |= 1048576;
        w();
        return this;
    }

    @NonNull
    public T b(@NonNull a<?> aVar) {
        if (this.D) {
            return (T) d().b(aVar);
        }
        if (l(aVar.f11750a, 2)) {
            this.f11751b = aVar.f11751b;
        }
        if (l(aVar.f11750a, 262144)) {
            this.E = aVar.E;
        }
        if (l(aVar.f11750a, 1048576)) {
            this.H = aVar.H;
        }
        if (l(aVar.f11750a, 4)) {
            this.f11752c = aVar.f11752c;
        }
        if (l(aVar.f11750a, 8)) {
            this.f11753d = aVar.f11753d;
        }
        if (l(aVar.f11750a, 16)) {
            this.f11754e = aVar.f11754e;
            this.f11755f = 0;
            this.f11750a &= -33;
        }
        if (l(aVar.f11750a, 32)) {
            this.f11755f = aVar.f11755f;
            this.f11754e = null;
            this.f11750a &= -17;
        }
        if (l(aVar.f11750a, 64)) {
            this.f11756i = aVar.f11756i;
            this.f11757p = 0;
            this.f11750a &= -129;
        }
        if (l(aVar.f11750a, 128)) {
            this.f11757p = aVar.f11757p;
            this.f11756i = null;
            this.f11750a &= -65;
        }
        if (l(aVar.f11750a, 256)) {
            this.f11758q = aVar.f11758q;
        }
        if (l(aVar.f11750a, 512)) {
            this.f11760s = aVar.f11760s;
            this.f11759r = aVar.f11759r;
        }
        if (l(aVar.f11750a, 1024)) {
            this.f11761t = aVar.f11761t;
        }
        if (l(aVar.f11750a, 4096)) {
            this.A = aVar.A;
        }
        if (l(aVar.f11750a, 8192)) {
            this.f11763w = aVar.f11763w;
            this.f11764x = 0;
            this.f11750a &= -16385;
        }
        if (l(aVar.f11750a, 16384)) {
            this.f11764x = aVar.f11764x;
            this.f11763w = null;
            this.f11750a &= -8193;
        }
        if (l(aVar.f11750a, 32768)) {
            this.C = aVar.C;
        }
        if (l(aVar.f11750a, 65536)) {
            this.f11762v = aVar.f11762v;
        }
        if (l(aVar.f11750a, 131072)) {
            this.u = aVar.u;
        }
        if (l(aVar.f11750a, 2048)) {
            this.f11766z.putAll(aVar.f11766z);
            this.G = aVar.G;
        }
        if (l(aVar.f11750a, 524288)) {
            this.F = aVar.F;
        }
        if (!this.f11762v) {
            this.f11766z.clear();
            int i10 = this.f11750a & (-2049);
            this.u = false;
            this.f11750a = i10 & (-131073);
            this.G = true;
        }
        this.f11750a |= aVar.f11750a;
        this.f11765y.f20607b.l(aVar.f11765y.f20607b);
        w();
        return this;
    }

    @NonNull
    public T c() {
        if (this.B && !this.D) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.D = true;
        return m();
    }

    @Override // 
    public T d() {
        try {
            T t7 = (T) super.clone();
            k6.g gVar = new k6.g();
            t7.f11765y = gVar;
            gVar.f20607b.l(this.f11765y.f20607b);
            h7.b bVar = new h7.b();
            t7.f11766z = bVar;
            bVar.putAll(this.f11766z);
            t7.B = false;
            t7.D = false;
            return t7;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    @NonNull
    public T e(@NonNull Class<?> cls) {
        if (this.D) {
            return (T) d().e(cls);
        }
        this.A = cls;
        this.f11750a |= 4096;
        w();
        return this;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (Float.compare(aVar.f11751b, this.f11751b) == 0 && this.f11755f == aVar.f11755f && h7.k.a(this.f11754e, aVar.f11754e) && this.f11757p == aVar.f11757p && h7.k.a(this.f11756i, aVar.f11756i) && this.f11764x == aVar.f11764x && h7.k.a(this.f11763w, aVar.f11763w) && this.f11758q == aVar.f11758q && this.f11759r == aVar.f11759r && this.f11760s == aVar.f11760s && this.u == aVar.u && this.f11762v == aVar.f11762v && this.E == aVar.E && this.F == aVar.F && this.f11752c.equals(aVar.f11752c) && this.f11753d == aVar.f11753d && this.f11765y.equals(aVar.f11765y) && this.f11766z.equals(aVar.f11766z) && this.A.equals(aVar.A) && h7.k.a(this.f11761t, aVar.f11761t) && h7.k.a(this.C, aVar.C)) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    public T f(@NonNull l lVar) {
        if (this.D) {
            return (T) d().f(lVar);
        }
        h7.j.b(lVar);
        this.f11752c = lVar;
        this.f11750a |= 4;
        w();
        return this;
    }

    @NonNull
    public T g(@NonNull u6.j jVar) {
        k6.f fVar = u6.j.f32182f;
        h7.j.b(jVar);
        return x(fVar, jVar);
    }

    public final int hashCode() {
        float f10 = this.f11751b;
        char[] cArr = h7.k.f15616a;
        return h7.k.e(h7.k.e(h7.k.e(h7.k.e(h7.k.e(h7.k.e(h7.k.e((((((((((((((h7.k.e((h7.k.e((h7.k.e(((Float.floatToIntBits(f10) + 527) * 31) + this.f11755f, this.f11754e) * 31) + this.f11757p, this.f11756i) * 31) + this.f11764x, this.f11763w) * 31) + (this.f11758q ? 1 : 0)) * 31) + this.f11759r) * 31) + this.f11760s) * 31) + (this.u ? 1 : 0)) * 31) + (this.f11762v ? 1 : 0)) * 31) + (this.E ? 1 : 0)) * 31) + (this.F ? 1 : 0), this.f11752c), this.f11753d), this.f11765y), this.f11766z), this.A), this.f11761t), this.C);
    }

    @NonNull
    public T i(int i10) {
        if (this.D) {
            return (T) d().i(i10);
        }
        this.f11755f = i10;
        int i11 = this.f11750a | 32;
        this.f11754e = null;
        this.f11750a = i11 & (-17);
        w();
        return this;
    }

    @NonNull
    public T j(Drawable drawable) {
        if (this.D) {
            return (T) d().j(drawable);
        }
        this.f11754e = drawable;
        int i10 = this.f11750a | 16;
        this.f11755f = 0;
        this.f11750a = i10 & (-33);
        w();
        return this;
    }

    @NonNull
    public T k(@NonNull k6.b bVar) {
        h7.j.b(bVar);
        return (T) x(u6.k.f32184f, bVar).x(y6.i.f36706a, bVar);
    }

    @NonNull
    public T m() {
        this.B = true;
        return this;
    }

    @NonNull
    public a n() {
        if (this.D) {
            return d().n();
        }
        this.F = true;
        this.f11750a |= 524288;
        w();
        return this;
    }

    @NonNull
    public T o() {
        return (T) r(u6.j.f32179c, new u6.g());
    }

    @NonNull
    public T p() {
        T t7 = (T) r(u6.j.f32178b, new u6.h());
        t7.G = true;
        return t7;
    }

    @NonNull
    public T q() {
        T t7 = (T) r(u6.j.f32177a, new o());
        t7.G = true;
        return t7;
    }

    @NonNull
    public final a r(@NonNull u6.j jVar, @NonNull u6.e eVar) {
        if (this.D) {
            return d().r(jVar, eVar);
        }
        g(jVar);
        return B(eVar, false);
    }

    @NonNull
    public T s(int i10, int i11) {
        if (this.D) {
            return (T) d().s(i10, i11);
        }
        this.f11760s = i10;
        this.f11759r = i11;
        this.f11750a |= 512;
        w();
        return this;
    }

    @NonNull
    public T t(int i10) {
        if (this.D) {
            return (T) d().t(i10);
        }
        this.f11757p = i10;
        int i11 = this.f11750a | 128;
        this.f11756i = null;
        this.f11750a = i11 & (-65);
        w();
        return this;
    }

    @NonNull
    public T u(Drawable drawable) {
        if (this.D) {
            return (T) d().u(drawable);
        }
        this.f11756i = drawable;
        int i10 = this.f11750a | 64;
        this.f11757p = 0;
        this.f11750a = i10 & (-129);
        w();
        return this;
    }

    @NonNull
    public T v(@NonNull h hVar) {
        if (this.D) {
            return (T) d().v(hVar);
        }
        h7.j.b(hVar);
        this.f11753d = hVar;
        this.f11750a |= 8;
        w();
        return this;
    }

    @NonNull
    public final void w() {
        if (!this.B) {
        } else {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
    }

    @NonNull
    public <Y> T x(@NonNull k6.f<Y> fVar, @NonNull Y y10) {
        if (this.D) {
            return (T) d().x(fVar, y10);
        }
        h7.j.b(fVar);
        h7.j.b(y10);
        this.f11765y.f20607b.put(fVar, y10);
        w();
        return this;
    }

    @NonNull
    public T y(@NonNull k6.e eVar) {
        if (this.D) {
            return (T) d().y(eVar);
        }
        this.f11761t = eVar;
        this.f11750a |= 1024;
        w();
        return this;
    }

    @NonNull
    public T z(boolean z10) {
        if (this.D) {
            return (T) d().z(true);
        }
        this.f11758q = !z10;
        this.f11750a |= 256;
        w();
        return this;
    }
}
