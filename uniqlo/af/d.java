package af;

import af.f0;
import androidx.annotation.NonNull;

/* compiled from: AutoValue_CrashlyticsReport_ApplicationExitInfo_BuildIdMappingForArch.java */
/* loaded from: classes2.dex */
public final class d extends f0.a.AbstractC0003a {

    /* renamed from: a, reason: collision with root package name */
    public final String f665a;

    /* renamed from: b, reason: collision with root package name */
    public final String f666b;

    /* renamed from: c, reason: collision with root package name */
    public final String f667c;

    public d(String str, String str2, String str3) {
        this.f665a = str;
        this.f666b = str2;
        this.f667c = str3;
    }

    @Override // af.f0.a.AbstractC0003a
    @NonNull
    public final String a() {
        return this.f665a;
    }

    @Override // af.f0.a.AbstractC0003a
    @NonNull
    public final String b() {
        return this.f667c;
    }

    @Override // af.f0.a.AbstractC0003a
    @NonNull
    public final String c() {
        return this.f666b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f0.a.AbstractC0003a)) {
            return false;
        }
        f0.a.AbstractC0003a abstractC0003a = (f0.a.AbstractC0003a) obj;
        if (this.f665a.equals(abstractC0003a.a()) && this.f666b.equals(abstractC0003a.c()) && this.f667c.equals(abstractC0003a.b())) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f665a.hashCode() ^ 1000003) * 1000003) ^ this.f666b.hashCode()) * 1000003) ^ this.f667c.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BuildIdMappingForArch{arch=");
        sb2.append(this.f665a);
        sb2.append(", libraryName=");
        sb2.append(this.f666b);
        sb2.append(", buildId=");
        return a0.a.n(sb2, this.f667c, "}");
    }
}
