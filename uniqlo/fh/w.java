package fh;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SessionGenerator.kt */
/* loaded from: classes2.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f13977a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f13978b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13979c;

    /* renamed from: d, reason: collision with root package name */
    public final long f13980d;

    public w(@NotNull String sessionId, @NotNull String firstSessionId, int i10, long j10) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(firstSessionId, "firstSessionId");
        this.f13977a = sessionId;
        this.f13978b = firstSessionId;
        this.f13979c = i10;
        this.f13980d = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        if (Intrinsics.a(this.f13977a, wVar.f13977a) && Intrinsics.a(this.f13978b, wVar.f13978b) && this.f13979c == wVar.f13979c && this.f13980d == wVar.f13980d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f13980d) + ag.x.c(this.f13979c, a0.a.d(this.f13978b, this.f13977a.hashCode() * 31, 31), 31);
    }

    @NotNull
    public final String toString() {
        return "SessionDetails(sessionId=" + this.f13977a + ", firstSessionId=" + this.f13978b + ", sessionIndex=" + this.f13979c + ", sessionStartTimestampUs=" + this.f13980d + ')';
    }
}
