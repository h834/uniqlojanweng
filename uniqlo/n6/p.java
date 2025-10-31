package n6;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import java.util.Map;

/* compiled from: EngineKey.java */
/* loaded from: classes.dex */
public final class p implements k6.e {

    /* renamed from: b, reason: collision with root package name */
    public final Object f24233b;

    /* renamed from: c, reason: collision with root package name */
    public final int f24234c;

    /* renamed from: d, reason: collision with root package name */
    public final int f24235d;

    /* renamed from: e, reason: collision with root package name */
    public final Class<?> f24236e;

    /* renamed from: f, reason: collision with root package name */
    public final Class<?> f24237f;

    /* renamed from: g, reason: collision with root package name */
    public final k6.e f24238g;
    public final Map<Class<?>, k6.k<?>> h;

    /* renamed from: i, reason: collision with root package name */
    public final k6.g f24239i;

    /* renamed from: j, reason: collision with root package name */
    public int f24240j;

    public p(Object obj, k6.e eVar, int i10, int i11, h7.b bVar, Class cls, Class cls2, k6.g gVar) {
        h7.j.b(obj);
        this.f24233b = obj;
        if (eVar != null) {
            this.f24238g = eVar;
            this.f24234c = i10;
            this.f24235d = i11;
            h7.j.b(bVar);
            this.h = bVar;
            if (cls != null) {
                this.f24236e = cls;
                if (cls2 != null) {
                    this.f24237f = cls2;
                    h7.j.b(gVar);
                    this.f24239i = gVar;
                    return;
                }
                throw new NullPointerException("Transcode class must not be null");
            }
            throw new NullPointerException("Resource class must not be null");
        }
        throw new NullPointerException("Signature must not be null");
    }

    @Override // k6.e
    public final void a(@NonNull MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // k6.e
    public final boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        if (!this.f24233b.equals(pVar.f24233b) || !this.f24238g.equals(pVar.f24238g) || this.f24235d != pVar.f24235d || this.f24234c != pVar.f24234c || !this.h.equals(pVar.h) || !this.f24236e.equals(pVar.f24236e) || !this.f24237f.equals(pVar.f24237f) || !this.f24239i.equals(pVar.f24239i)) {
            return false;
        }
        return true;
    }

    @Override // k6.e
    public final int hashCode() {
        if (this.f24240j == 0) {
            int hashCode = this.f24233b.hashCode();
            this.f24240j = hashCode;
            int hashCode2 = ((((this.f24238g.hashCode() + (hashCode * 31)) * 31) + this.f24234c) * 31) + this.f24235d;
            this.f24240j = hashCode2;
            int hashCode3 = this.h.hashCode() + (hashCode2 * 31);
            this.f24240j = hashCode3;
            int hashCode4 = this.f24236e.hashCode() + (hashCode3 * 31);
            this.f24240j = hashCode4;
            int hashCode5 = this.f24237f.hashCode() + (hashCode4 * 31);
            this.f24240j = hashCode5;
            this.f24240j = this.f24239i.hashCode() + (hashCode5 * 31);
        }
        return this.f24240j;
    }

    public final String toString() {
        return "EngineKey{model=" + this.f24233b + ", width=" + this.f24234c + ", height=" + this.f24235d + ", resourceClass=" + this.f24236e + ", transcodeClass=" + this.f24237f + ", signature=" + this.f24238g + ", hashCode=" + this.f24240j + ", transformations=" + this.h + ", options=" + this.f24239i + '}';
    }
}
