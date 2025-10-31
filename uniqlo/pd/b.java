package pd;

import com.google.android.play.core.install.InstallState;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes2.dex */
public final class b extends InstallState {

    /* renamed from: a, reason: collision with root package name */
    public final int f27375a;

    /* renamed from: b, reason: collision with root package name */
    public final long f27376b;

    /* renamed from: c, reason: collision with root package name */
    public final long f27377c;

    /* renamed from: d, reason: collision with root package name */
    public final int f27378d;

    /* renamed from: e, reason: collision with root package name */
    public final String f27379e;

    public b(int i10, long j10, long j11, int i11, String str) {
        this.f27375a = i10;
        this.f27376b = j10;
        this.f27377c = j11;
        this.f27378d = i11;
        if (str != null) {
            this.f27379e = str;
            return;
        }
        throw new NullPointerException("Null packageName");
    }

    @Override // com.google.android.play.core.install.InstallState
    public final long a() {
        return this.f27376b;
    }

    @Override // com.google.android.play.core.install.InstallState
    public final int b() {
        return this.f27378d;
    }

    @Override // com.google.android.play.core.install.InstallState
    public final int c() {
        return this.f27375a;
    }

    @Override // com.google.android.play.core.install.InstallState
    public final String d() {
        return this.f27379e;
    }

    @Override // com.google.android.play.core.install.InstallState
    public final long e() {
        return this.f27377c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InstallState) {
            InstallState installState = (InstallState) obj;
            if (this.f27375a == installState.c() && this.f27376b == installState.a() && this.f27377c == installState.e() && this.f27378d == installState.b() && this.f27379e.equals(installState.d())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f27375a ^ 1000003;
        long j10 = this.f27376b;
        long j11 = this.f27377c;
        return (((((((i10 * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f27378d) * 1000003) ^ this.f27379e.hashCode();
    }

    public final String toString() {
        return "InstallState{installStatus=" + this.f27375a + ", bytesDownloaded=" + this.f27376b + ", totalBytesToDownload=" + this.f27377c + ", installErrorCode=" + this.f27378d + ", packageName=" + this.f27379e + "}";
    }
}
