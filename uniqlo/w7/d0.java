package w7;

import org.jetbrains.annotations.NotNull;

/* compiled from: WaitingRoomStatus.kt */
/* loaded from: classes.dex */
public abstract class d0 {

    /* compiled from: WaitingRoomStatus.kt */
    /* loaded from: classes.dex */
    public static final class a extends d0 {

        /* renamed from: a, reason: collision with root package name */
        public final a0 f34072a;

        public a(a0 a0Var) {
            this.f34072a = a0Var;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f34072a == ((a) obj).f34072a) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            a0 a0Var = this.f34072a;
            if (a0Var == null) {
                return 0;
            }
            return a0Var.hashCode();
        }

        @NotNull
        public final String toString() {
            return "BackFromWaitingRoom(endpoint=" + this.f34072a + ')';
        }
    }

    /* compiled from: WaitingRoomStatus.kt */
    /* loaded from: classes.dex */
    public static final class b extends d0 {

        /* renamed from: a, reason: collision with root package name */
        public final a0 f34073a;

        public b(a0 a0Var) {
            this.f34073a = a0Var;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f34073a == ((b) obj).f34073a) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            a0 a0Var = this.f34073a;
            if (a0Var == null) {
                return 0;
            }
            return a0Var.hashCode();
        }

        @NotNull
        public final String toString() {
            return "Enter(endpoint=" + this.f34073a + ')';
        }
    }

    /* compiled from: WaitingRoomStatus.kt */
    /* loaded from: classes.dex */
    public static final class c extends d0 {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public static final c f34074a = new c();
    }
}
