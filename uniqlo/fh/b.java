package fh;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ApplicationInfo.kt */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f13853a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f13854b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f13855c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f13856d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final q f13857e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final a f13858f;

    public b(@NotNull String appId, @NotNull String deviceModel, @NotNull String osVersion, @NotNull q logEnvironment, @NotNull a androidAppInfo) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter("2.0.6", "sessionSdkVersion");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(logEnvironment, "logEnvironment");
        Intrinsics.checkNotNullParameter(androidAppInfo, "androidAppInfo");
        this.f13853a = appId;
        this.f13854b = deviceModel;
        this.f13855c = "2.0.6";
        this.f13856d = osVersion;
        this.f13857e = logEnvironment;
        this.f13858f = androidAppInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (Intrinsics.a(this.f13853a, bVar.f13853a) && Intrinsics.a(this.f13854b, bVar.f13854b) && Intrinsics.a(this.f13855c, bVar.f13855c) && Intrinsics.a(this.f13856d, bVar.f13856d) && this.f13857e == bVar.f13857e && Intrinsics.a(this.f13858f, bVar.f13858f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f13858f.hashCode() + ((this.f13857e.hashCode() + a0.a.d(this.f13856d, a0.a.d(this.f13855c, a0.a.d(this.f13854b, this.f13853a.hashCode() * 31, 31), 31), 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "ApplicationInfo(appId=" + this.f13853a + ", deviceModel=" + this.f13854b + ", sessionSdkVersion=" + this.f13855c + ", osVersion=" + this.f13856d + ", logEnvironment=" + this.f13857e + ", androidAppInfo=" + this.f13858f + ')';
    }
}
