package fh;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ApplicationInfo.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f13831a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f13832b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f13833c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f13834d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final r f13835e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final List<r> f13836f;

    public a(@NotNull String packageName, @NotNull String versionName, @NotNull String appBuildVersion, @NotNull String deviceManufacturer, @NotNull r currentProcessDetails, @NotNull ArrayList appProcessDetails) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        Intrinsics.checkNotNullParameter(appBuildVersion, "appBuildVersion");
        Intrinsics.checkNotNullParameter(deviceManufacturer, "deviceManufacturer");
        Intrinsics.checkNotNullParameter(currentProcessDetails, "currentProcessDetails");
        Intrinsics.checkNotNullParameter(appProcessDetails, "appProcessDetails");
        this.f13831a = packageName;
        this.f13832b = versionName;
        this.f13833c = appBuildVersion;
        this.f13834d = deviceManufacturer;
        this.f13835e = currentProcessDetails;
        this.f13836f = appProcessDetails;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f13831a, aVar.f13831a) && Intrinsics.a(this.f13832b, aVar.f13832b) && Intrinsics.a(this.f13833c, aVar.f13833c) && Intrinsics.a(this.f13834d, aVar.f13834d) && Intrinsics.a(this.f13835e, aVar.f13835e) && Intrinsics.a(this.f13836f, aVar.f13836f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f13836f.hashCode() + ((this.f13835e.hashCode() + a0.a.d(this.f13834d, a0.a.d(this.f13833c, a0.a.d(this.f13832b, this.f13831a.hashCode() * 31, 31), 31), 31)) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AndroidApplicationInfo(packageName=");
        sb2.append(this.f13831a);
        sb2.append(", versionName=");
        sb2.append(this.f13832b);
        sb2.append(", appBuildVersion=");
        sb2.append(this.f13833c);
        sb2.append(", deviceManufacturer=");
        sb2.append(this.f13834d);
        sb2.append(", currentProcessDetails=");
        sb2.append(this.f13835e);
        sb2.append(", appProcessDetails=");
        return ag.x.j(sb2, this.f13836f, ')');
    }
}
