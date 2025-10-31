package xe;

import androidx.annotation.NonNull;
import xe.g0;

/* compiled from: AutoValue_InstallIdProvider_InstallIds.java */
/* loaded from: classes2.dex */
public final class c extends g0.a {

    /* renamed from: a, reason: collision with root package name */
    public final String f35552a;

    /* renamed from: b, reason: collision with root package name */
    public final String f35553b;

    /* renamed from: c, reason: collision with root package name */
    public final String f35554c;

    public c(String str, String str2, String str3) {
        if (str != null) {
            this.f35552a = str;
            this.f35553b = str2;
            this.f35554c = str3;
            return;
        }
        throw new NullPointerException("Null crashlyticsInstallId");
    }

    @Override // xe.g0.a
    @NonNull
    public final String a() {
        return this.f35552a;
    }

    @Override // xe.g0.a
    public final String b() {
        return this.f35554c;
    }

    @Override // xe.g0.a
    public final String c() {
        return this.f35553b;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0.a)) {
            return false;
        }
        g0.a aVar = (g0.a) obj;
        if (this.f35552a.equals(aVar.a()) && ((str = this.f35553b) != null ? str.equals(aVar.c()) : aVar.c() == null)) {
            String str2 = this.f35554c;
            if (str2 == null) {
                if (aVar.b() == null) {
                    return true;
                }
            } else if (str2.equals(aVar.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = (this.f35552a.hashCode() ^ 1000003) * 1000003;
        int i10 = 0;
        String str = this.f35553b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode2 ^ hashCode) * 1000003;
        String str2 = this.f35554c;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return i11 ^ i10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InstallIds{crashlyticsInstallId=");
        sb2.append(this.f35552a);
        sb2.append(", firebaseInstallationId=");
        sb2.append(this.f35553b);
        sb2.append(", firebaseAuthenticationToken=");
        return a0.a.n(sb2, this.f35554c, "}");
    }
}
