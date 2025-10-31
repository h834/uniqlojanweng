package g7;

import androidx.annotation.NonNull;
import h7.j;
import java.security.MessageDigest;
import k6.e;

/* compiled from: ObjectKey.java */
/* loaded from: classes.dex */
public final class d implements e {

    /* renamed from: b, reason: collision with root package name */
    public final Object f14652b;

    public d(@NonNull Object obj) {
        j.b(obj);
        this.f14652b = obj;
    }

    @Override // k6.e
    public final void a(@NonNull MessageDigest messageDigest) {
        messageDigest.update(this.f14652b.toString().getBytes(e.f20601a));
    }

    @Override // k6.e
    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f14652b.equals(((d) obj).f14652b);
        }
        return false;
    }

    @Override // k6.e
    public final int hashCode() {
        return this.f14652b.hashCode();
    }

    public final String toString() {
        return "ObjectKey{object=" + this.f14652b + '}';
    }
}
