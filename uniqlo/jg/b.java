package jg;

import androidx.annotation.NonNull;
import jg.f;

/* compiled from: AutoValue_TokenResult.java */
/* loaded from: classes2.dex */
public final class b extends f {

    /* renamed from: a, reason: collision with root package name */
    public final String f18023a;

    /* renamed from: b, reason: collision with root package name */
    public final long f18024b;

    /* renamed from: c, reason: collision with root package name */
    public final f.a f18025c;

    public b(String str, long j10, f.a aVar) {
        this.f18023a = str;
        this.f18024b = j10;
        this.f18025c = aVar;
    }

    @Override // jg.f
    public final f.a a() {
        return this.f18025c;
    }

    @Override // jg.f
    public final String b() {
        return this.f18023a;
    }

    @Override // jg.f
    @NonNull
    public final long c() {
        return this.f18024b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        String str = this.f18023a;
        if (str != null ? str.equals(fVar.b()) : fVar.b() == null) {
            if (this.f18024b == fVar.c()) {
                f.a aVar = this.f18025c;
                if (aVar == null) {
                    if (fVar.a() == null) {
                        return true;
                    }
                } else if (aVar.equals(fVar.a())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i10 = 0;
        String str = this.f18023a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        long j10 = this.f18024b;
        int i11 = (((hashCode ^ 1000003) * 1000003) ^ ((int) ((j10 >>> 32) ^ j10))) * 1000003;
        f.a aVar = this.f18025c;
        if (aVar != null) {
            i10 = aVar.hashCode();
        }
        return i10 ^ i11;
    }

    public final String toString() {
        return "TokenResult{token=" + this.f18023a + ", tokenExpirationTimestamp=" + this.f18024b + ", responseCode=" + this.f18025c + "}";
    }
}
