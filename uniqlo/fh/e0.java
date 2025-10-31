package fh;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SessionEvent.kt */
/* loaded from: classes2.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f13887a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f13888b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13889c;

    /* renamed from: d, reason: collision with root package name */
    public final long f13890d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final j f13891e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f13892f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final String f13893g;

    public e0(@NotNull String sessionId, @NotNull String firstSessionId, int i10, long j10, @NotNull j dataCollectionStatus, @NotNull String firebaseInstallationId, @NotNull String firebaseAuthenticationToken) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(firstSessionId, "firstSessionId");
        Intrinsics.checkNotNullParameter(dataCollectionStatus, "dataCollectionStatus");
        Intrinsics.checkNotNullParameter(firebaseInstallationId, "firebaseInstallationId");
        Intrinsics.checkNotNullParameter(firebaseAuthenticationToken, "firebaseAuthenticationToken");
        this.f13887a = sessionId;
        this.f13888b = firstSessionId;
        this.f13889c = i10;
        this.f13890d = j10;
        this.f13891e = dataCollectionStatus;
        this.f13892f = firebaseInstallationId;
        this.f13893g = firebaseAuthenticationToken;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        if (Intrinsics.a(this.f13887a, e0Var.f13887a) && Intrinsics.a(this.f13888b, e0Var.f13888b) && this.f13889c == e0Var.f13889c && this.f13890d == e0Var.f13890d && Intrinsics.a(this.f13891e, e0Var.f13891e) && Intrinsics.a(this.f13892f, e0Var.f13892f) && Intrinsics.a(this.f13893g, e0Var.f13893g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f13893g.hashCode() + a0.a.d(this.f13892f, (this.f13891e.hashCode() + a2.p.b(this.f13890d, ag.x.c(this.f13889c, a0.a.d(this.f13888b, this.f13887a.hashCode() * 31, 31), 31), 31)) * 31, 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SessionInfo(sessionId=");
        sb2.append(this.f13887a);
        sb2.append(", firstSessionId=");
        sb2.append(this.f13888b);
        sb2.append(", sessionIndex=");
        sb2.append(this.f13889c);
        sb2.append(", eventTimestampUs=");
        sb2.append(this.f13890d);
        sb2.append(", dataCollectionStatus=");
        sb2.append(this.f13891e);
        sb2.append(", firebaseInstallationId=");
        sb2.append(this.f13892f);
        sb2.append(", firebaseAuthenticationToken=");
        return androidx.activity.b.h(sb2, this.f13893g, ')');
    }
}
