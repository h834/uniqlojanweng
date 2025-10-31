package n9;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MembershipPayBanner.kt */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Map<b, a> f24331a;

    /* compiled from: MembershipPayBanner.kt */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final String f24332a;

        /* renamed from: b, reason: collision with root package name */
        public final String f24333b;

        public a(String str, String str2) {
            this.f24332a = str;
            this.f24333b = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.a(this.f24332a, aVar.f24332a) && Intrinsics.a(this.f24333b, aVar.f24333b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode;
            int i10 = 0;
            String str = this.f24332a;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = hashCode * 31;
            String str2 = this.f24333b;
            if (str2 != null) {
                i10 = str2.hashCode();
            }
            return i11 + i10;
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Content(linkUrl=");
            sb2.append(this.f24332a);
            sb2.append(", imageUrl=");
            return androidx.activity.b.h(sb2, this.f24333b, ')');
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: MembershipPayBanner.kt */
    /* loaded from: classes.dex */
    public static final class b {
        private static final /* synthetic */ fs.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;

        @NotNull
        private final String value;
        public static final b UNLINKED = new b("UNLINKED", 0, "unlinked");
        public static final b REGISTERED = new b("REGISTERED", 1, "registered");
        public static final b UNREGISTERED = new b("UNREGISTERED", 2, "unregistered");

        private static final /* synthetic */ b[] $values() {
            return new b[]{UNLINKED, REGISTERED, UNREGISTERED};
        }

        static {
            b[] $values = $values();
            $VALUES = $values;
            $ENTRIES = fs.b.a($values);
        }

        private b(String str, int i10, String str2) {
            this.value = str2;
        }

        @NotNull
        public static fs.a<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    public i(@NotNull LinkedHashMap contentsMap) {
        Intrinsics.checkNotNullParameter(contentsMap, "contentsMap");
        this.f24331a = contentsMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof i) && Intrinsics.a(this.f24331a, ((i) obj).f24331a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f24331a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "MembershipPayBanner(contentsMap=" + this.f24331a + ')';
    }
}
