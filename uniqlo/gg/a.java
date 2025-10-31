package gg;

import a2.p;
import androidx.annotation.NonNull;

/* compiled from: AutoValue_InstallationTokenResult.java */
/* loaded from: classes2.dex */
public final class a extends f {

    /* renamed from: a, reason: collision with root package name */
    public final String f14771a;

    /* renamed from: b, reason: collision with root package name */
    public final long f14772b;

    /* renamed from: c, reason: collision with root package name */
    public final long f14773c;

    public a(String str, long j10, long j11) {
        this.f14771a = str;
        this.f14772b = j10;
        this.f14773c = j11;
    }

    @Override // gg.f
    @NonNull
    public final String a() {
        return this.f14771a;
    }

    @Override // gg.f
    @NonNull
    public final long b() {
        return this.f14773c;
    }

    @Override // gg.f
    @NonNull
    public final long c() {
        return this.f14772b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f14771a.equals(fVar.a()) && this.f14772b == fVar.c() && this.f14773c == fVar.b()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f14771a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f14772b;
        long j11 = this.f14773c;
        return ((hashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InstallationTokenResult{token=");
        sb2.append(this.f14771a);
        sb2.append(", tokenExpirationTimestamp=");
        sb2.append(this.f14772b);
        sb2.append(", tokenCreationTimestamp=");
        return p.j(sb2, this.f14773c, "}");
    }
}
