package fh;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SessionEvent.kt */
/* loaded from: classes2.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final i f13921a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final i f13922b;

    /* renamed from: c, reason: collision with root package name */
    public final double f13923c;

    public j(@NotNull i performance, @NotNull i crashlytics, double d5) {
        Intrinsics.checkNotNullParameter(performance, "performance");
        Intrinsics.checkNotNullParameter(crashlytics, "crashlytics");
        this.f13921a = performance;
        this.f13922b = crashlytics;
        this.f13923c = d5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (this.f13921a == jVar.f13921a && this.f13922b == jVar.f13922b && Double.compare(this.f13923c, jVar.f13923c) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Double.hashCode(this.f13923c) + ((this.f13922b.hashCode() + (this.f13921a.hashCode() * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "DataCollectionStatus(performance=" + this.f13921a + ", crashlytics=" + this.f13922b + ", sessionSamplingRate=" + this.f13923c + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public j() {
        this(r0, r0, 1.0d);
        i iVar = i.COLLECTION_SDK_NOT_INSTALLED;
    }
}
