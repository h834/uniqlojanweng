package em;

import a2.p;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.m;
import zr.z;

/* compiled from: SearchHistoryBusinessModel.kt */
/* loaded from: classes2.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final long f13321a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final i f13322b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f13323c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f13324d;

    /* renamed from: e, reason: collision with root package name */
    public final long f13325e;

    /* renamed from: f, reason: collision with root package name */
    public final a f13326f;

    /* renamed from: g, reason: collision with root package name */
    public final a f13327g;
    public final a h;

    /* renamed from: i, reason: collision with root package name */
    public final int f13328i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final String f13329j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final String f13330k;

    /* renamed from: l, reason: collision with root package name */
    public final String f13331l;

    /* compiled from: SearchHistoryBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final Integer f13332a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f13333b;

        /* renamed from: c, reason: collision with root package name */
        public final String f13334c;

        public a(Integer num, @NotNull String name, String str) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.f13332a = num;
            this.f13333b = name;
            this.f13334c = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.a(this.f13332a, aVar.f13332a) && Intrinsics.a(this.f13333b, aVar.f13333b) && Intrinsics.a(this.f13334c, aVar.f13334c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode;
            int i10 = 0;
            Integer num = this.f13332a;
            if (num == null) {
                hashCode = 0;
            } else {
                hashCode = num.hashCode();
            }
            int d5 = a0.a.d(this.f13333b, hashCode * 31, 31);
            String str = this.f13334c;
            if (str != null) {
                i10 = str.hashCode();
            }
            return d5 + i10;
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("TaxonomyItem(id=");
            sb2.append(this.f13332a);
            sb2.append(", name=");
            sb2.append(this.f13333b);
            sb2.append(", key=");
            return a0.a.n(sb2, this.f13334c, ")");
        }
    }

    /* compiled from: SearchHistoryBusinessModel.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13335a;

        static {
            int[] iArr = new int[i.values().length];
            try {
                iArr[i.CATEGORY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[i.NEWCATEGORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f13335a = iArr;
        }
    }

    public g(long j10, @NotNull i type, @NotNull String str, @NotNull String url, long j11, a aVar, a aVar2, a aVar3, int i10) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String keyword = str;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(url, "url");
        this.f13321a = j10;
        this.f13322b = type;
        this.f13323c = keyword;
        this.f13324d = url;
        this.f13325e = j11;
        this.f13326f = aVar;
        this.f13327g = aVar2;
        this.h = aVar3;
        this.f13328i = i10;
        int[] iArr = b.f13335a;
        int i11 = iArr[type.ordinal()];
        if (i11 == 1 || i11 == 2) {
            str2 = aVar2 != null ? aVar2.f13333b : null;
            if (str2 == null) {
                str2 = "";
            }
        } else {
            str2 = keyword;
        }
        this.f13329j = str2;
        int i12 = iArr[type.ordinal()];
        if (i12 != 1) {
            if (i12 == 2 && aVar2 != null && (str6 = aVar2.f13333b) != null) {
                keyword = str6;
            }
        } else if (aVar3 == null || (keyword = aVar3.f13333b) == null) {
            keyword = aVar2 != null ? aVar2.f13333b : null;
            if (keyword == null) {
                keyword = "";
            }
        }
        this.f13330k = keyword;
        int i13 = iArr[type.ordinal()];
        if (i13 == 1) {
            if ((aVar != null ? aVar.f13333b : null) != null) {
                if ((aVar2 != null ? aVar2.f13333b : null) != null) {
                    String upperCase = aVar.f13333b.toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    String[] elements = {upperCase, aVar2.f13333b};
                    Intrinsics.checkNotNullParameter(elements, "elements");
                    r11 = z.z(m.h(elements), " / ", null, null, null, 62);
                }
            }
            if (aVar != null && (str3 = aVar.f13333b) != null) {
                r11 = str3.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(r11, "toUpperCase(...)");
            }
        } else if (i13 == 2) {
            String[] elements2 = new String[2];
            if (aVar == null || (str5 = aVar.f13333b) == null) {
                str4 = null;
            } else {
                str4 = str5.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(str4, "toUpperCase(...)");
            }
            elements2[0] = str4;
            elements2[1] = aVar3 != null ? aVar3.f13333b : null;
            Intrinsics.checkNotNullParameter(elements2, "elements");
            r11 = z.z(m.h(elements2), " / ", null, null, null, 62);
        }
        this.f13331l = r11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f13321a == gVar.f13321a && this.f13322b == gVar.f13322b && Intrinsics.a(this.f13323c, gVar.f13323c) && Intrinsics.a(this.f13324d, gVar.f13324d) && this.f13325e == gVar.f13325e && Intrinsics.a(this.f13326f, gVar.f13326f) && Intrinsics.a(this.f13327g, gVar.f13327g) && Intrinsics.a(this.h, gVar.h) && this.f13328i == gVar.f13328i) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int b9 = p.b(this.f13325e, a0.a.d(this.f13324d, a0.a.d(this.f13323c, (this.f13322b.hashCode() + (Long.hashCode(this.f13321a) * 31)) * 31, 31), 31), 31);
        int i10 = 0;
        a aVar = this.f13326f;
        if (aVar == null) {
            hashCode = 0;
        } else {
            hashCode = aVar.hashCode();
        }
        int i11 = (b9 + hashCode) * 31;
        a aVar2 = this.f13327g;
        if (aVar2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = aVar2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        a aVar3 = this.h;
        if (aVar3 != null) {
            i10 = aVar3.hashCode();
        }
        return Integer.hashCode(this.f13328i) + ((i12 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SearchHistory(id=");
        sb2.append(this.f13321a);
        sb2.append(", type=");
        sb2.append(this.f13322b);
        sb2.append(", keyword=");
        sb2.append(this.f13323c);
        sb2.append(", url=");
        sb2.append(this.f13324d);
        sb2.append(", timestamp=");
        sb2.append(this.f13325e);
        sb2.append(", genderTaxonomy=");
        sb2.append(this.f13326f);
        sb2.append(", classTaxonomy=");
        sb2.append(this.f13327g);
        sb2.append(", categoryTaxonomy=");
        sb2.append(this.h);
        sb2.append(", depth=");
        return a0.f.k(sb2, this.f13328i, ")");
    }

    public /* synthetic */ g(i iVar, String str, String str2, long j10, a aVar, a aVar2, a aVar3, int i10, int i11) {
        this(0L, iVar, (i11 & 4) != 0 ? "" : str, (i11 & 8) != 0 ? "" : str2, (i11 & 16) != 0 ? 0L : j10, (i11 & 32) != 0 ? null : aVar, (i11 & 64) != 0 ? null : aVar2, (i11 & 128) != 0 ? null : aVar3, (i11 & 256) != 0 ? 0 : i10);
    }
}
