package nd;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes2.dex */
public final class o extends c {

    /* renamed from: a, reason: collision with root package name */
    public final int f24402a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f24403b;

    public /* synthetic */ o(int i10, boolean z10) {
        this.f24402a = i10;
        this.f24403b = z10;
    }

    @Override // nd.c
    public final boolean a() {
        return this.f24403b;
    }

    @Override // nd.c
    public final int b() {
        return this.f24402a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f24402a == cVar.b() && this.f24403b == cVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int i11 = this.f24402a ^ 1000003;
        if (true != this.f24403b) {
            i10 = 1237;
        } else {
            i10 = 1231;
        }
        return (i11 * 1000003) ^ i10;
    }

    public final String toString() {
        return "AppUpdateOptions{appUpdateType=" + this.f24402a + ", allowAssetPackDeletion=" + this.f24403b + "}";
    }
}
