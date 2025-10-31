package l5;

import org.jetbrains.annotations.NotNull;

/* compiled from: WorkConstraintsTracker.kt */
/* loaded from: classes.dex */
public abstract class b {

    /* compiled from: WorkConstraintsTracker.kt */
    /* loaded from: classes.dex */
    public static final class a extends b {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f22176a = new a();
    }

    /* compiled from: WorkConstraintsTracker.kt */
    /* renamed from: l5.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0287b extends b {

        /* renamed from: a, reason: collision with root package name */
        public final int f22177a;

        public C0287b(int i10) {
            this.f22177a = i10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof C0287b) && this.f22177a == ((C0287b) obj).f22177a) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f22177a);
        }

        @NotNull
        public final String toString() {
            return androidx.activity.b.g(new StringBuilder("ConstraintsNotMet(reason="), this.f22177a, ')');
        }
    }
}
