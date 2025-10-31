package n6;

import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* compiled from: ResourceCacheKey.java */
/* loaded from: classes.dex */
public final class x implements k6.e {

    /* renamed from: j, reason: collision with root package name */
    public static final h7.g<Class<?>, byte[]> f24268j = new h7.g<>(50);

    /* renamed from: b, reason: collision with root package name */
    public final o6.b f24269b;

    /* renamed from: c, reason: collision with root package name */
    public final k6.e f24270c;

    /* renamed from: d, reason: collision with root package name */
    public final k6.e f24271d;

    /* renamed from: e, reason: collision with root package name */
    public final int f24272e;

    /* renamed from: f, reason: collision with root package name */
    public final int f24273f;

    /* renamed from: g, reason: collision with root package name */
    public final Class<?> f24274g;
    public final k6.g h;

    /* renamed from: i, reason: collision with root package name */
    public final k6.k<?> f24275i;

    public x(o6.b bVar, k6.e eVar, k6.e eVar2, int i10, int i11, k6.k<?> kVar, Class<?> cls, k6.g gVar) {
        this.f24269b = bVar;
        this.f24270c = eVar;
        this.f24271d = eVar2;
        this.f24272e = i10;
        this.f24273f = i11;
        this.f24275i = kVar;
        this.f24274g = cls;
        this.h = gVar;
    }

    @Override // k6.e
    public final void a(@NonNull MessageDigest messageDigest) {
        Object obj;
        o6.b bVar = this.f24269b;
        byte[] bArr = (byte[]) bVar.d();
        ByteBuffer.wrap(bArr).putInt(this.f24272e).putInt(this.f24273f).array();
        this.f24271d.a(messageDigest);
        this.f24270c.a(messageDigest);
        messageDigest.update(bArr);
        k6.k<?> kVar = this.f24275i;
        if (kVar != null) {
            kVar.a(messageDigest);
        }
        this.h.a(messageDigest);
        h7.g<Class<?>, byte[]> gVar = f24268j;
        Class<?> cls = this.f24274g;
        synchronized (gVar) {
            obj = gVar.f15609a.get(cls);
        }
        byte[] bArr2 = (byte[]) obj;
        if (bArr2 == null) {
            bArr2 = cls.getName().getBytes(k6.e.f20601a);
            gVar.c(cls, bArr2);
        }
        messageDigest.update(bArr2);
        bVar.put(bArr);
    }

    @Override // k6.e
    public final boolean equals(Object obj) {
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        if (this.f24273f != xVar.f24273f || this.f24272e != xVar.f24272e || !h7.k.a(this.f24275i, xVar.f24275i) || !this.f24274g.equals(xVar.f24274g) || !this.f24270c.equals(xVar.f24270c) || !this.f24271d.equals(xVar.f24271d) || !this.h.equals(xVar.h)) {
            return false;
        }
        return true;
    }

    @Override // k6.e
    public final int hashCode() {
        int hashCode = ((((this.f24271d.hashCode() + (this.f24270c.hashCode() * 31)) * 31) + this.f24272e) * 31) + this.f24273f;
        k6.k<?> kVar = this.f24275i;
        if (kVar != null) {
            hashCode = (hashCode * 31) + kVar.hashCode();
        }
        return this.h.hashCode() + ((this.f24274g.hashCode() + (hashCode * 31)) * 31);
    }

    public final String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f24270c + ", signature=" + this.f24271d + ", width=" + this.f24272e + ", height=" + this.f24273f + ", decodedResourceClass=" + this.f24274g + ", transformation='" + this.f24275i + "', options=" + this.h + '}';
    }
}
