package w7;

import org.jetbrains.annotations.NotNull;

/* compiled from: UserAgentProvider.kt */
/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f34065a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f34066b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f34067c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f34068d;

    public b0(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        a0.a.t(str, "brand", str2, "region", str3, "versionName", str4, "applicationId");
        this.f34065a = str;
        this.f34066b = str2;
        this.f34067c = str3;
        this.f34068d = str4;
    }

    @NotNull
    public final String a() {
        boolean z10;
        String str = this.f34066b;
        if (str.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        String str2 = null;
        if (!z10) {
            str = null;
        }
        if (str != null) {
            str2 = str.concat("-");
        }
        if (str2 == null) {
            str2 = "";
        }
        StringBuilder sb2 = new StringBuilder("FRNativeApp/");
        a2.p.q(sb2, this.f34065a, "-android-", str2);
        sb2.append(this.f34067c);
        sb2.append('/');
        sb2.append(this.f34068d);
        return sb2.toString();
    }
}
