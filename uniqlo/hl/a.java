package hl;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MemberBannerBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Map<String, C0213a> f15962a;

    /* compiled from: MemberBannerBusinessModel.kt */
    /* renamed from: hl.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0213a {

        /* renamed from: a, reason: collision with root package name */
        public final String f15963a;

        /* renamed from: b, reason: collision with root package name */
        public final String f15964b;

        public C0213a(String str, String str2) {
            this.f15963a = str;
            this.f15964b = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0213a)) {
                return false;
            }
            C0213a c0213a = (C0213a) obj;
            if (Intrinsics.a(this.f15963a, c0213a.f15963a) && Intrinsics.a(this.f15964b, c0213a.f15964b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode;
            int i10 = 0;
            String str = this.f15963a;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = hashCode * 31;
            String str2 = this.f15964b;
            if (str2 != null) {
                i10 = str2.hashCode();
            }
            return i11 + i10;
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Content(linkUrl=");
            sb2.append(this.f15963a);
            sb2.append(", imageUrl=");
            return a0.a.n(sb2, this.f15964b, ")");
        }
    }

    public a(@NotNull LinkedHashMap type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.f15962a = type;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof a) && Intrinsics.a(this.f15962a, ((a) obj).f15962a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f15962a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "MemberBannerBusinessModel(type=" + this.f15962a + ")";
    }
}
