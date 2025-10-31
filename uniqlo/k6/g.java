package k6;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import k6.f;

/* compiled from: Options.java */
/* loaded from: classes.dex */
public final class g implements e {

    /* renamed from: b, reason: collision with root package name */
    public final h7.b f20607b = new h7.b();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // k6.e
    public final void a(@NonNull MessageDigest messageDigest) {
        int i10 = 0;
        while (true) {
            h7.b bVar = this.f20607b;
            if (i10 < bVar.f33700c) {
                f fVar = (f) bVar.k(i10);
                V o10 = this.f20607b.o(i10);
                f.b<T> bVar2 = fVar.f20604b;
                if (fVar.f20606d == null) {
                    fVar.f20606d = fVar.f20605c.getBytes(e.f20601a);
                }
                bVar2.a(fVar.f20606d, o10, messageDigest);
                i10++;
            } else {
                return;
            }
        }
    }

    public final <T> T c(@NonNull f<T> fVar) {
        h7.b bVar = this.f20607b;
        if (bVar.containsKey(fVar)) {
            return (T) bVar.getOrDefault(fVar, null);
        }
        return fVar.f20603a;
    }

    @Override // k6.e
    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f20607b.equals(((g) obj).f20607b);
        }
        return false;
    }

    @Override // k6.e
    public final int hashCode() {
        return this.f20607b.hashCode();
    }

    public final String toString() {
        return "Options{values=" + this.f20607b + '}';
    }
}
