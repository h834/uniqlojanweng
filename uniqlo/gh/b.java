package gh;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SessionSubscriber.kt */
/* loaded from: classes2.dex */
public interface b {

    /* compiled from: SessionSubscriber.kt */
    /* loaded from: classes2.dex */
    public enum a {
        CRASHLYTICS,
        PERFORMANCE,
        MATT_SAYS_HI
    }

    /* compiled from: SessionSubscriber.kt */
    /* renamed from: gh.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0199b {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f14798a;

        public C0199b(@NotNull String sessionId) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            this.f14798a = sessionId;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof C0199b) && Intrinsics.a(this.f14798a, ((C0199b) obj).f14798a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f14798a.hashCode();
        }

        @NotNull
        public final String toString() {
            return androidx.activity.b.h(new StringBuilder("SessionDetails(sessionId="), this.f14798a, ')');
        }
    }

    void a(@NotNull C0199b c0199b);

    boolean b();

    @NotNull
    a c();
}
