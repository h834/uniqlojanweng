package fh;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SessionEvent.kt */
/* loaded from: classes2.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final m f13981a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final e0 f13982b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final b f13983c;

    public x(@NotNull m eventType, @NotNull e0 sessionData, @NotNull b applicationInfo) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(sessionData, "sessionData");
        Intrinsics.checkNotNullParameter(applicationInfo, "applicationInfo");
        this.f13981a = eventType;
        this.f13982b = sessionData;
        this.f13983c = applicationInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        if (this.f13981a == xVar.f13981a && Intrinsics.a(this.f13982b, xVar.f13982b) && Intrinsics.a(this.f13983c, xVar.f13983c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f13983c.hashCode() + ((this.f13982b.hashCode() + (this.f13981a.hashCode() * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "SessionEvent(eventType=" + this.f13981a + ", sessionData=" + this.f13982b + ", applicationInfo=" + this.f13983c + ')';
    }
}
