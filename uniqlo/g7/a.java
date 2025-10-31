package g7;

import androidx.annotation.NonNull;
import h7.k;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import k6.e;

/* compiled from: AndroidResourceSignature.java */
/* loaded from: classes.dex */
public final class a implements e {

    /* renamed from: b, reason: collision with root package name */
    public final int f14648b;

    /* renamed from: c, reason: collision with root package name */
    public final e f14649c;

    public a(int i10, e eVar) {
        this.f14648b = i10;
        this.f14649c = eVar;
    }

    @Override // k6.e
    public final void a(@NonNull MessageDigest messageDigest) {
        this.f14649c.a(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f14648b).array());
    }

    @Override // k6.e
    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f14648b != aVar.f14648b || !this.f14649c.equals(aVar.f14649c)) {
            return false;
        }
        return true;
    }

    @Override // k6.e
    public final int hashCode() {
        return k.e(this.f14648b, this.f14649c);
    }
}
