package kk;

import a0.f;
import a2.p;
import ag.x;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.e;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponListBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f21416a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<b> f21417b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: CouponListBusinessModel.kt */
    /* renamed from: kk.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class EnumC0273a {
        private static final /* synthetic */ fs.a $ENTRIES;
        private static final /* synthetic */ EnumC0273a[] $VALUES;

        @NotNull
        public static final C0274a Companion;
        public static final EnumC0273a STORE = new EnumC0273a("STORE", 0);
        public static final EnumC0273a EC = new EnumC0273a("EC", 1);

        /* compiled from: CouponListBusinessModel.kt */
        /* renamed from: kk.a$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0274a {
        }

        private static final /* synthetic */ EnumC0273a[] $values() {
            return new EnumC0273a[]{STORE, EC};
        }

        static {
            EnumC0273a[] $values = $values();
            $VALUES = $values;
            $ENTRIES = fs.b.a($values);
            Companion = new C0274a();
        }

        private EnumC0273a(String str, int i10) {
        }

        @NotNull
        public static fs.a<EnumC0273a> getEntries() {
            return $ENTRIES;
        }

        public static EnumC0273a valueOf(String str) {
            return (EnumC0273a) Enum.valueOf(EnumC0273a.class, str);
        }

        public static EnumC0273a[] values() {
            return (EnumC0273a[]) $VALUES.clone();
        }
    }

    /* compiled from: CouponListBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f21418a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f21419b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final String f21420c;

        /* renamed from: d, reason: collision with root package name */
        public final Date f21421d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final String f21422e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final String f21423f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        public final String f21424g;
        public final String h;

        /* renamed from: i, reason: collision with root package name */
        @NotNull
        public final List<EnumC0273a> f21425i;

        /* renamed from: j, reason: collision with root package name */
        public final boolean f21426j;

        /* renamed from: k, reason: collision with root package name */
        public final boolean f21427k;

        /* renamed from: l, reason: collision with root package name */
        public boolean f21428l;

        public b() {
            throw null;
        }

        public b(String id2, String memberCouponId, String name, Date date, String commentAvailableStores, String commentCaution, String commentDetailedDescription, String str, ArrayList environments, boolean z10, boolean z11) {
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(memberCouponId, "memberCouponId");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(commentAvailableStores, "commentAvailableStores");
            Intrinsics.checkNotNullParameter(commentCaution, "commentCaution");
            Intrinsics.checkNotNullParameter(commentDetailedDescription, "commentDetailedDescription");
            Intrinsics.checkNotNullParameter(environments, "environments");
            this.f21418a = id2;
            this.f21419b = memberCouponId;
            this.f21420c = name;
            this.f21421d = date;
            this.f21422e = commentAvailableStores;
            this.f21423f = commentCaution;
            this.f21424g = commentDetailedDescription;
            this.h = str;
            this.f21425i = environments;
            this.f21426j = z10;
            this.f21427k = z11;
            this.f21428l = false;
        }

        @NotNull
        public final String a() {
            boolean z10;
            String str = this.f21423f;
            if (str.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            String str2 = this.f21424g;
            if (z10) {
                return x.h(str, "\n", str2);
            }
            return str2;
        }

        public final boolean b() {
            Date date = this.f21421d;
            if (date == null || this.f21426j) {
                return false;
            }
            long currentTimeMillis = System.currentTimeMillis();
            e eVar = new e(currentTimeMillis, 604800000 + currentTimeMillis);
            long time = date.getTime();
            if (currentTimeMillis > time || time > eVar.f21812b) {
                return false;
            }
            return true;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.a(this.f21418a, bVar.f21418a) && Intrinsics.a(this.f21419b, bVar.f21419b) && Intrinsics.a(this.f21420c, bVar.f21420c) && Intrinsics.a(this.f21421d, bVar.f21421d) && Intrinsics.a(this.f21422e, bVar.f21422e) && Intrinsics.a(this.f21423f, bVar.f21423f) && Intrinsics.a(this.f21424g, bVar.f21424g) && Intrinsics.a(this.h, bVar.h) && Intrinsics.a(this.f21425i, bVar.f21425i) && this.f21426j == bVar.f21426j && this.f21427k == bVar.f21427k && this.f21428l == bVar.f21428l) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode;
            int d5 = a0.a.d(this.f21420c, a0.a.d(this.f21419b, this.f21418a.hashCode() * 31, 31), 31);
            int i10 = 0;
            Date date = this.f21421d;
            if (date == null) {
                hashCode = 0;
            } else {
                hashCode = date.hashCode();
            }
            int d10 = a0.a.d(this.f21424g, a0.a.d(this.f21423f, a0.a.d(this.f21422e, (d5 + hashCode) * 31, 31), 31), 31);
            String str = this.h;
            if (str != null) {
                i10 = str.hashCode();
            }
            return Boolean.hashCode(this.f21428l) + f.d(this.f21427k, f.d(this.f21426j, p.c(this.f21425i, (d10 + i10) * 31, 31), 31), 31);
        }

        @NotNull
        public final String toString() {
            return "Item(id=" + this.f21418a + ", memberCouponId=" + this.f21419b + ", name=" + this.f21420c + ", endTime=" + this.f21421d + ", commentAvailableStores=" + this.f21422e + ", commentCaution=" + this.f21423f + ", commentDetailedDescription=" + this.f21424g + ", imageUrl=" + this.h + ", environments=" + this.f21425i + ", isUsed=" + this.f21426j + ", isRead=" + this.f21427k + ", isShowingDetails=" + this.f21428l + ")";
        }
    }

    public a(@NotNull String memberId, @NotNull List<b> items) {
        Intrinsics.checkNotNullParameter(memberId, "memberId");
        Intrinsics.checkNotNullParameter(items, "items");
        this.f21416a = memberId;
        this.f21417b = items;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f21416a, aVar.f21416a) && Intrinsics.a(this.f21417b, aVar.f21417b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f21417b.hashCode() + (this.f21416a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "CouponListBusinessModel(memberId=" + this.f21416a + ", items=" + this.f21417b + ")";
    }
}
