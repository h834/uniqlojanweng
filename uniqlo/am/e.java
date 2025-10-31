package am;

import a2.p;
import ag.x;
import an.s1;
import com.uniqlo.sg.catalogue.R;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductListBusinessModel.kt */
/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final g f1233a;

    /* renamed from: b, reason: collision with root package name */
    public final c f1234b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<f> f1235c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final List<a> f1236d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final List<d> f1237e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final List<b> f1238f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final List<h> f1239g;

    @NotNull
    public final List<h> h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final List<h> f1240i;

    /* compiled from: ProductListBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f1241a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f1242b;

        /* renamed from: c, reason: collision with root package name */
        public final String f1243c;

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final String f1244d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final String f1245e;

        public a(@NotNull String str, @NotNull String str2, String str3, @NotNull String str4, @NotNull String str5) {
            a0.a.t(str, "filterCode", str2, "textColorHex", str4, "name", str5, "code");
            this.f1241a = str;
            this.f1242b = str2;
            this.f1243c = str3;
            this.f1244d = str4;
            this.f1245e = str5;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.a(this.f1241a, aVar.f1241a) && Intrinsics.a(this.f1242b, aVar.f1242b) && Intrinsics.a(this.f1243c, aVar.f1243c) && Intrinsics.a(this.f1244d, aVar.f1244d) && Intrinsics.a(this.f1245e, aVar.f1245e)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode;
            int d5 = a0.a.d(this.f1242b, this.f1241a.hashCode() * 31, 31);
            String str = this.f1243c;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            return this.f1245e.hashCode() + a0.a.d(this.f1244d, (d5 + hashCode) * 31, 31);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Color(filterCode=");
            sb2.append(this.f1241a);
            sb2.append(", textColorHex=");
            sb2.append(this.f1242b);
            sb2.append(", backgroundColorHex=");
            sb2.append(this.f1243c);
            sb2.append(", name=");
            sb2.append(this.f1244d);
            sb2.append(", code=");
            return a0.a.n(sb2, this.f1245e, ")");
        }
    }

    /* compiled from: ProductListBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f1246a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f1247b;

        public b(@NotNull String code, @NotNull String name) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(name, "name");
            this.f1246a = code;
            this.f1247b = name;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.a(this.f1246a, bVar.f1246a) && Intrinsics.a(this.f1247b, bVar.f1247b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f1247b.hashCode() + (this.f1246a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Flag(code=");
            sb2.append(this.f1246a);
            sb2.append(", name=");
            return a0.a.n(sb2, this.f1247b, ")");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ProductListBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class c {
        private static final /* synthetic */ fs.a $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;

        @NotNull
        public static final a Companion;
        private final int code;
        private final int labelId;
        public static final c STORE_AND_ONLINE = new c("STORE_AND_ONLINE", 0, 1, R.string.text_search_filter_all_stock_both);
        public static final c ONLINE_ONLY = new c("ONLINE_ONLY", 1, 0, R.string.text_search_filter_online_store_stock_only);
        public static final c STORE_ONLY = new c("STORE_ONLY", 2, 2, R.string.text_search_filter_in_store_only);

        /* compiled from: ProductListBusinessModel.kt */
        /* loaded from: classes2.dex */
        public static final class a {
            @NotNull
            public static c a(Integer num) {
                c cVar = c.STORE_AND_ONLINE;
                int code = cVar.getCode();
                if (num == null || num.intValue() != code) {
                    c cVar2 = c.ONLINE_ONLY;
                    int code2 = cVar2.getCode();
                    if (num == null || num.intValue() != code2) {
                        c cVar3 = c.STORE_ONLY;
                        int code3 = cVar3.getCode();
                        if (num != null && num.intValue() == code3) {
                            return cVar3;
                        }
                        if (num == null) {
                            return cVar2;
                        }
                        throw new TypeCastException();
                    }
                    return cVar2;
                }
                return cVar;
            }
        }

        private static final /* synthetic */ c[] $values() {
            return new c[]{STORE_AND_ONLINE, ONLINE_ONLY, STORE_ONLY};
        }

        static {
            c[] $values = $values();
            $VALUES = $values;
            $ENTRIES = fs.b.a($values);
            Companion = new a();
        }

        private c(String str, int i10, int i11, int i12) {
            this.code = i11;
            this.labelId = i12;
        }

        @NotNull
        public static fs.a<c> getEntries() {
            return $ENTRIES;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }

        public final int getCode() {
            return this.code;
        }

        public final int getLabelId() {
            return this.labelId;
        }
    }

    /* compiled from: ProductListBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        public final int f1248a;

        /* renamed from: b, reason: collision with root package name */
        public final float f1249b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f1250c;

        /* compiled from: ProductListBusinessModel.kt */
        /* loaded from: classes2.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f1251a;

            static {
                int[] iArr = new int[s1.values().length];
                try {
                    iArr[s1.CA.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[s1.PH.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[s1.JP.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[s1.SG.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[s1.MY.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[s1.AU.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[s1.TH.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[s1.IN.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[s1.ID.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[s1.VN.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                f1251a = iArr;
            }
        }

        public d(float f10, int i10, boolean z10) {
            this.f1248a = i10;
            this.f1249b = f10;
            this.f1250c = z10;
        }

        @NotNull
        public final String a(@NotNull s1 region) {
            Intrinsics.checkNotNullParameter(region, "region");
            String language = Locale.getDefault().getLanguage();
            int i10 = a.f1251a[region.ordinal()];
            float f10 = this.f1249b;
            switch (i10) {
                case 1:
                    if (language.equals(Locale.FRENCH.getLanguage())) {
                        return a0.f.n(new Object[]{Float.valueOf(f10)}, 1, EnumC0019e.CA_FR.getValue(), "format(...)");
                    }
                    return a0.f.n(new Object[]{Float.valueOf(f10)}, 1, EnumC0019e.CA.getValue(), "format(...)");
                case 2:
                    return a0.f.n(new Object[]{Float.valueOf(f10)}, 1, EnumC0019e.PH.getValue(), "format(...)");
                case 3:
                    return a0.f.n(new Object[]{Integer.valueOf((int) f10)}, 1, EnumC0019e.JP.getValue(), "format(...)");
                case 4:
                    return a0.f.n(new Object[]{Float.valueOf(f10)}, 1, EnumC0019e.SG.getValue(), "format(...)");
                case 5:
                    return a0.f.n(new Object[]{Float.valueOf(f10)}, 1, EnumC0019e.MY.getValue(), "format(...)");
                case 6:
                    return a0.f.n(new Object[]{Float.valueOf(f10)}, 1, EnumC0019e.AU.getValue(), "format(...)");
                case 7:
                    if (Intrinsics.a(language, "th")) {
                        return a0.f.n(new Object[]{Float.valueOf(f10)}, 1, EnumC0019e.TH_TH.getValue(), "format(...)");
                    }
                    return a0.f.n(new Object[]{Float.valueOf(f10)}, 1, EnumC0019e.TH.getValue(), "format(...)");
                case 8:
                    return a0.f.n(new Object[]{Float.valueOf(f10)}, 1, EnumC0019e.IN.getValue(), "format(...)");
                case 9:
                    String format = String.format(new Locale("in", "id"), EnumC0019e.ID.getValue(), Arrays.copyOf(new Object[]{Float.valueOf(f10)}, 1));
                    Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                    return format;
                case 10:
                    String format2 = String.format(new Locale("vi", "vn"), EnumC0019e.VN.getValue(), Arrays.copyOf(new Object[]{Float.valueOf(f10)}, 1));
                    Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
                    return format2;
                default:
                    return a0.f.n(new Object[]{Float.valueOf(f10)}, 1, EnumC0019e.CA.getValue(), "format(...)");
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f1248a == dVar.f1248a && Float.compare(this.f1249b, dVar.f1249b) == 0 && this.f1250c == dVar.f1250c) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f1250c) + x.b(this.f1249b, Integer.hashCode(this.f1248a) * 31, 31);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Price(key=");
            sb2.append(this.f1248a);
            sb2.append(", value=");
            sb2.append(this.f1249b);
            sb2.append(", isMax=");
            return a0.f.m(sb2, this.f1250c, ")");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ProductListBusinessModel.kt */
    /* renamed from: am.e$e, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class EnumC0019e {
        private static final /* synthetic */ fs.a $ENTRIES;
        private static final /* synthetic */ EnumC0019e[] $VALUES;

        @NotNull
        private final String value;
        public static final EnumC0019e JP = new EnumC0019e("JP", 0, "¥%,d");
        public static final EnumC0019e CA = new EnumC0019e("CA", 1, "CAD $ %,.2f");
        public static final EnumC0019e CA_FR = new EnumC0019e("CA_FR", 2, "%,.2f $ CAD");
        public static final EnumC0019e PH = new EnumC0019e("PH", 3, "PHP %,.2f");
        public static final EnumC0019e SG = new EnumC0019e("SG", 4, "S$%,.2f");
        public static final EnumC0019e MY = new EnumC0019e("MY", 5, "RM %,.2f");
        public static final EnumC0019e AU = new EnumC0019e("AU", 6, "$%,.2f");
        public static final EnumC0019e TH = new EnumC0019e("TH", 7, "%,.0f THB");
        public static final EnumC0019e TH_TH = new EnumC0019e("TH_TH", 8, "%,.0f บาท");
        public static final EnumC0019e IN = new EnumC0019e("IN", 9, "Rs. %,.2f");
        public static final EnumC0019e ID = new EnumC0019e("ID", 10, "Rp%,.0f");
        public static final EnumC0019e VN = new EnumC0019e("VN", 11, "%,.0f VND");

        private static final /* synthetic */ EnumC0019e[] $values() {
            return new EnumC0019e[]{JP, CA, CA_FR, PH, SG, MY, AU, TH, TH_TH, IN, ID, VN};
        }

        static {
            EnumC0019e[] $values = $values();
            $VALUES = $values;
            $ENTRIES = fs.b.a($values);
        }

        private EnumC0019e(String str, int i10, String str2) {
            this.value = str2;
        }

        @NotNull
        public static fs.a<EnumC0019e> getEntries() {
            return $ENTRIES;
        }

        public static EnumC0019e valueOf(String str) {
            return (EnumC0019e) Enum.valueOf(EnumC0019e.class, str);
        }

        public static EnumC0019e[] values() {
            return (EnumC0019e[]) $VALUES.clone();
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    /* compiled from: ProductListBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class f {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final Set<String> f1252a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f1253b;

        public f(@NotNull String name, @NotNull Set codes) {
            Intrinsics.checkNotNullParameter(codes, "codes");
            Intrinsics.checkNotNullParameter(name, "name");
            this.f1252a = codes;
            this.f1253b = name;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            if (Intrinsics.a(this.f1252a, fVar.f1252a) && Intrinsics.a(this.f1253b, fVar.f1253b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f1253b.hashCode() + (this.f1252a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            return "Size(codes=" + this.f1252a + ", name=" + this.f1253b + ")";
        }
    }

    /* compiled from: ProductListBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static class g {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f1254a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f1255b;

        /* compiled from: ProductListBusinessModel.kt */
        /* loaded from: classes2.dex */
        public static final class a extends g {
            public a() {
                super("", "");
            }
        }

        public g(@NotNull String id2, @NotNull String name) {
            Intrinsics.checkNotNullParameter(id2, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            this.f1254a = id2;
            this.f1255b = name;
        }
    }

    /* compiled from: ProductListBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class h {

        /* renamed from: a, reason: collision with root package name */
        public final int f1256a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f1257b;

        public h(int i10, @NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.f1256a = i10;
            this.f1257b = name;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            if (this.f1256a == hVar.f1256a && Intrinsics.a(this.f1257b, hVar.f1257b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f1257b.hashCode() + (Integer.hashCode(this.f1256a) * 31);
        }

        @NotNull
        public final String toString() {
            return "Taxonomy(id=" + this.f1256a + ", name=" + this.f1257b + ")";
        }
    }

    public e(g gVar, c cVar, @NotNull List<f> sizes, @NotNull List<a> colors, @NotNull List<d> prices, @NotNull List<b> flags, @NotNull List<h> genders, @NotNull List<h> classes, @NotNull List<h> categories) {
        Intrinsics.checkNotNullParameter(sizes, "sizes");
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(prices, "prices");
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.checkNotNullParameter(genders, "genders");
        Intrinsics.checkNotNullParameter(classes, "classes");
        Intrinsics.checkNotNullParameter(categories, "categories");
        this.f1233a = gVar;
        this.f1234b = cVar;
        this.f1235c = sizes;
        this.f1236d = colors;
        this.f1237e = prices;
        this.f1238f = flags;
        this.f1239g = genders;
        this.h = classes;
        this.f1240i = categories;
    }

    public static e a(e eVar, g gVar, c cVar) {
        List<f> sizes = eVar.f1235c;
        List<a> colors = eVar.f1236d;
        List<d> prices = eVar.f1237e;
        List<b> flags = eVar.f1238f;
        List<h> genders = eVar.f1239g;
        List<h> classes = eVar.h;
        List<h> categories = eVar.f1240i;
        Intrinsics.checkNotNullParameter(sizes, "sizes");
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(prices, "prices");
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.checkNotNullParameter(genders, "genders");
        Intrinsics.checkNotNullParameter(classes, "classes");
        Intrinsics.checkNotNullParameter(categories, "categories");
        return new e(gVar, cVar, sizes, colors, prices, flags, genders, classes, categories);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (Intrinsics.a(this.f1233a, eVar.f1233a) && this.f1234b == eVar.f1234b && Intrinsics.a(this.f1235c, eVar.f1235c) && Intrinsics.a(this.f1236d, eVar.f1236d) && Intrinsics.a(this.f1237e, eVar.f1237e) && Intrinsics.a(this.f1238f, eVar.f1238f) && Intrinsics.a(this.f1239g, eVar.f1239g) && Intrinsics.a(this.h, eVar.h) && Intrinsics.a(this.f1240i, eVar.f1240i)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i10 = 0;
        g gVar = this.f1233a;
        if (gVar == null) {
            hashCode = 0;
        } else {
            hashCode = gVar.hashCode();
        }
        int i11 = hashCode * 31;
        c cVar = this.f1234b;
        if (cVar != null) {
            i10 = cVar.hashCode();
        }
        return this.f1240i.hashCode() + p.c(this.h, p.c(this.f1239g, p.c(this.f1238f, p.c(this.f1237e, p.c(this.f1236d, p.c(this.f1235c, (i11 + i10) * 31, 31), 31), 31), 31), 31), 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProductAggregations(store=");
        sb2.append(this.f1233a);
        sb2.append(", inventoryCondition=");
        sb2.append(this.f1234b);
        sb2.append(", sizes=");
        sb2.append(this.f1235c);
        sb2.append(", colors=");
        sb2.append(this.f1236d);
        sb2.append(", prices=");
        sb2.append(this.f1237e);
        sb2.append(", flags=");
        sb2.append(this.f1238f);
        sb2.append(", genders=");
        sb2.append(this.f1239g);
        sb2.append(", classes=");
        sb2.append(this.h);
        sb2.append(", categories=");
        return androidx.activity.b.i(sb2, this.f1240i, ")");
    }
}
