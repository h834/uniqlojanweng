package n6;

import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* compiled from: DataCacheKey.java */
/* loaded from: classes.dex */
public final class f implements k6.e {

    /* renamed from: b, reason: collision with root package name */
    public final k6.e f24126b;

    /* renamed from: c, reason: collision with root package name */
    public final k6.e f24127c;

    public f(k6.e eVar, k6.e eVar2) {
        this.f24126b = eVar;
        this.f24127c = eVar2;
    }

    @Override // k6.e
    public final void a(@NonNull MessageDigest messageDigest) {
        this.f24126b.a(messageDigest);
        this.f24127c.a(messageDigest);
    }

    @Override // k6.e
    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (!this.f24126b.equals(fVar.f24126b) || !this.f24127c.equals(fVar.f24127c)) {
            return false;
        }
        return true;
    }

    @Override // k6.e
    public final int hashCode() {
        return this.f24127c.hashCode() + (this.f24126b.hashCode() * 31);
    }

    public final String toString() {
        return "DataCacheKey{sourceKey=" + this.f24126b + ", signature=" + this.f24127c + '}';
    }
}
