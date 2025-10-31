package k9;

import org.jetbrains.annotations.NotNull;

/* compiled from: EmailVerification.kt */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("emailVerified")
    private final boolean f20712a;

    public final boolean a() {
        return this.f20712a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof p) && this.f20712a == ((p) obj).f20712a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f20712a);
    }

    @NotNull
    public final String toString() {
        return a0.f.l(new StringBuilder("EmailVerificationResult(emailVerified="), this.f20712a, ')');
    }
}
