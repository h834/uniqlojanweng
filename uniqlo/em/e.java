package em;

import a2.p;
import ag.x;
import gk.c0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: KeywordSuggestionBusinessModel.kt */
/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<c> f13290a;

    /* renamed from: b, reason: collision with root package name */
    public final List<d> f13291b;

    /* renamed from: c, reason: collision with root package name */
    public final List<b> f13292c;

    /* renamed from: d, reason: collision with root package name */
    public final List<a> f13293d;

    /* compiled from: KeywordSuggestionBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @kh.b("title")
        private final String f13294a;

        /* renamed from: b, reason: collision with root package name */
        @kh.b("id")
        private final Integer f13295b;

        /* renamed from: c, reason: collision with root package name */
        @kh.b("l1CategoryName")
        private final String f13296c;

        /* renamed from: d, reason: collision with root package name */
        @kh.b("l1CategoryId")
        private final Integer f13297d;

        /* renamed from: e, reason: collision with root package name */
        @kh.b("l2CategoryName")
        private final String f13298e;

        /* renamed from: f, reason: collision with root package name */
        @kh.b("l2CategoryId")
        private final Integer f13299f;

        /* renamed from: g, reason: collision with root package name */
        @kh.b("nextCategories")
        @NotNull
        private final List<em.a> f13300g;
        public final String h;

        /* renamed from: i, reason: collision with root package name */
        public final String f13301i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(String str, Integer num, String str2, Integer num2, String str3, Integer num3, @NotNull List<? extends em.a> nextCategories, String str4, String str5) {
            Intrinsics.checkNotNullParameter(nextCategories, "nextCategories");
            this.f13294a = str;
            this.f13295b = num;
            this.f13296c = str2;
            this.f13297d = num2;
            this.f13298e = str3;
            this.f13299f = num3;
            this.f13300g = nextCategories;
            this.h = str4;
            this.f13301i = str5;
        }

        public static a a(a aVar, String str, String str2) {
            String str3 = aVar.f13294a;
            Integer num = aVar.f13295b;
            String str4 = aVar.f13296c;
            Integer num2 = aVar.f13297d;
            String str5 = aVar.f13298e;
            Integer num3 = aVar.f13299f;
            List<em.a> nextCategories = aVar.f13300g;
            Intrinsics.checkNotNullParameter(nextCategories, "nextCategories");
            return new a(str3, num, str4, num2, str5, num3, nextCategories, str, str2);
        }

        public final Integer b() {
            return this.f13295b;
        }

        public final Integer c() {
            return this.f13297d;
        }

        public final String d() {
            return this.f13296c;
        }

        public final Integer e() {
            return this.f13299f;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.a(this.f13294a, aVar.f13294a) && Intrinsics.a(this.f13295b, aVar.f13295b) && Intrinsics.a(this.f13296c, aVar.f13296c) && Intrinsics.a(this.f13297d, aVar.f13297d) && Intrinsics.a(this.f13298e, aVar.f13298e) && Intrinsics.a(this.f13299f, aVar.f13299f) && Intrinsics.a(this.f13300g, aVar.f13300g) && Intrinsics.a(this.h, aVar.h) && Intrinsics.a(this.f13301i, aVar.f13301i)) {
                return true;
            }
            return false;
        }

        public final String f() {
            return this.f13298e;
        }

        @NotNull
        public final List<em.a> g() {
            return this.f13300g;
        }

        public final String h() {
            return this.f13294a;
        }

        public final int hashCode() {
            int hashCode;
            int hashCode2;
            int hashCode3;
            int hashCode4;
            int hashCode5;
            int hashCode6;
            int hashCode7;
            String str = this.f13294a;
            int i10 = 0;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = hashCode * 31;
            Integer num = this.f13295b;
            if (num == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = num.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            String str2 = this.f13296c;
            if (str2 == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = str2.hashCode();
            }
            int i13 = (i12 + hashCode3) * 31;
            Integer num2 = this.f13297d;
            if (num2 == null) {
                hashCode4 = 0;
            } else {
                hashCode4 = num2.hashCode();
            }
            int i14 = (i13 + hashCode4) * 31;
            String str3 = this.f13298e;
            if (str3 == null) {
                hashCode5 = 0;
            } else {
                hashCode5 = str3.hashCode();
            }
            int i15 = (i14 + hashCode5) * 31;
            Integer num3 = this.f13299f;
            if (num3 == null) {
                hashCode6 = 0;
            } else {
                hashCode6 = num3.hashCode();
            }
            int c10 = p.c(this.f13300g, (i15 + hashCode6) * 31, 31);
            String str4 = this.h;
            if (str4 == null) {
                hashCode7 = 0;
            } else {
                hashCode7 = str4.hashCode();
            }
            int i16 = (c10 + hashCode7) * 31;
            String str5 = this.f13301i;
            if (str5 != null) {
                i10 = str5.hashCode();
            }
            return i16 + i10;
        }

        @NotNull
        public final String toString() {
            String str = this.f13294a;
            Integer num = this.f13295b;
            String str2 = this.f13296c;
            Integer num2 = this.f13297d;
            String str3 = this.f13298e;
            Integer num3 = this.f13299f;
            List<em.a> list = this.f13300g;
            StringBuilder sb2 = new StringBuilder("Categories(title=");
            sb2.append(str);
            sb2.append(", id=");
            sb2.append(num);
            sb2.append(", l1CategoryName=");
            sb2.append(str2);
            sb2.append(", l1CategoryId=");
            sb2.append(num2);
            sb2.append(", l2CategoryName=");
            sb2.append(str3);
            sb2.append(", l2CategoryId=");
            sb2.append(num3);
            sb2.append(", nextCategories=");
            sb2.append(list);
            sb2.append(", genderKey=");
            sb2.append(this.h);
            sb2.append(", classKey=");
            return a0.a.n(sb2, this.f13301i, ")");
        }
    }

    /* compiled from: KeywordSuggestionBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        @kh.b("title")
        private final String f13302a;

        /* renamed from: b, reason: collision with root package name */
        @kh.b("url")
        private final String f13303b;

        /* renamed from: c, reason: collision with root package name */
        @kh.b("image")
        private final String f13304c;

        public b(String str, String str2, String str3) {
            this.f13302a = str;
            this.f13303b = str2;
            this.f13304c = str3;
        }

        public final String a() {
            return this.f13302a;
        }

        public final String b() {
            return this.f13303b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.a(this.f13302a, bVar.f13302a) && Intrinsics.a(this.f13303b, bVar.f13303b) && Intrinsics.a(this.f13304c, bVar.f13304c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode;
            int hashCode2;
            String str = this.f13302a;
            int i10 = 0;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = hashCode * 31;
            String str2 = this.f13303b;
            if (str2 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = str2.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            String str3 = this.f13304c;
            if (str3 != null) {
                i10 = str3.hashCode();
            }
            return i12 + i10;
        }

        @NotNull
        public final String toString() {
            String str = this.f13302a;
            String str2 = this.f13303b;
            return a0.a.n(p.n("Features(title=", str, ", url=", str2, ", image="), this.f13304c, ")");
        }
    }

    /* compiled from: KeywordSuggestionBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final em.a f13305a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final em.a f13306b;

        /* renamed from: c, reason: collision with root package name */
        public final em.a f13307c;

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final List<em.a> f13308d;

        /* renamed from: e, reason: collision with root package name */
        public final int f13309e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final String f13310f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        public final c0 f13311g;

        @NotNull
        public final String h;

        public c(@NotNull em.a gender, @NotNull em.a _class, em.a aVar, @NotNull ArrayList nextCategories) {
            boolean z10;
            c0 c0Var;
            String str;
            Intrinsics.checkNotNullParameter(gender, "gender");
            Intrinsics.checkNotNullParameter(_class, "_class");
            Intrinsics.checkNotNullParameter(nextCategories, "nextCategories");
            this.f13305a = gender;
            this.f13306b = _class;
            this.f13307c = aVar;
            this.f13308d = nextCategories;
            if (aVar != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                Intrinsics.c(aVar);
            } else {
                aVar = _class;
            }
            this.f13309e = aVar.f13284a;
            this.f13310f = aVar.f13285b;
            if (z10) {
                c0Var = c0.CATEGORY;
            } else {
                c0Var = c0.CLASS;
            }
            this.f13311g = c0Var;
            if (z10) {
                str = x.h(gender.f13285b, " / ", _class.f13285b);
            } else {
                str = gender.f13285b;
            }
            this.h = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Intrinsics.a(this.f13305a, cVar.f13305a) && Intrinsics.a(this.f13306b, cVar.f13306b) && Intrinsics.a(this.f13307c, cVar.f13307c) && Intrinsics.a(this.f13308d, cVar.f13308d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode;
            int hashCode2 = (this.f13306b.hashCode() + (this.f13305a.hashCode() * 31)) * 31;
            em.a aVar = this.f13307c;
            if (aVar == null) {
                hashCode = 0;
            } else {
                hashCode = aVar.hashCode();
            }
            return this.f13308d.hashCode() + ((hashCode2 + hashCode) * 31);
        }

        @NotNull
        public final String toString() {
            return "Item(gender=" + this.f13305a + ", _class=" + this.f13306b + ", category=" + this.f13307c + ", nextCategories=" + this.f13308d + ")";
        }
    }

    /* compiled from: KeywordSuggestionBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        @kh.b("title")
        private final String f13312a;

        /* renamed from: b, reason: collision with root package name */
        @kh.b("l1CategoryId")
        private final Integer f13313b;

        /* renamed from: c, reason: collision with root package name */
        @kh.b("l1Category")
        private final String f13314c;

        public d(String str, Integer num, String str2) {
            this.f13312a = str;
            this.f13313b = num;
            this.f13314c = str2;
        }

        public final String a() {
            return this.f13314c;
        }

        public final Integer b() {
            return this.f13313b;
        }

        public final String c() {
            return this.f13312a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (Intrinsics.a(this.f13312a, dVar.f13312a) && Intrinsics.a(this.f13313b, dVar.f13313b) && Intrinsics.a(this.f13314c, dVar.f13314c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode;
            int hashCode2;
            String str = this.f13312a;
            int i10 = 0;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = hashCode * 31;
            Integer num = this.f13313b;
            if (num == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = num.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            String str2 = this.f13314c;
            if (str2 != null) {
                i10 = str2.hashCode();
            }
            return i12 + i10;
        }

        @NotNull
        public final String toString() {
            String str = this.f13312a;
            Integer num = this.f13313b;
            String str2 = this.f13314c;
            StringBuilder sb2 = new StringBuilder("Keywords(title=");
            sb2.append(str);
            sb2.append(", l1CategoryId=");
            sb2.append(num);
            sb2.append(", l1Category=");
            return a0.a.n(sb2, str2, ")");
        }
    }

    public e(@NotNull List<c> items, List<d> list, List<b> list2, List<a> list3) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.f13290a = items;
        this.f13291b = list;
        this.f13292c = list2;
        this.f13293d = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (Intrinsics.a(this.f13290a, eVar.f13290a) && Intrinsics.a(this.f13291b, eVar.f13291b) && Intrinsics.a(this.f13292c, eVar.f13292c) && Intrinsics.a(this.f13293d, eVar.f13293d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3 = this.f13290a.hashCode() * 31;
        int i10 = 0;
        List<d> list = this.f13291b;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        int i11 = (hashCode3 + hashCode) * 31;
        List<b> list2 = this.f13292c;
        if (list2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = list2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        List<a> list3 = this.f13293d;
        if (list3 != null) {
            i10 = list3.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public final String toString() {
        return "KeywordSuggestionBusinessModel(items=" + this.f13290a + ", keywords=" + this.f13291b + ", features=" + this.f13292c + ", categories=" + this.f13293d + ")";
    }
}
