package com.fastretailing.data.product.entity;

import a0.a;
import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductAggregations.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductAggregations {

    @b("colors")
    private final List<Color> colors;

    @b("flags")
    private final List<Flag> flags;

    @b("plds")
    private final List<Pld> plds;

    @b("prices")
    private final List<Price> prices;

    @b("ratings")
    private final List<Rating> ratings;

    @b("sizes")
    private final List<Size> sizes;

    @b("tree")
    private final Tree tree;

    /* compiled from: ProductAggregations.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Color {

        @b("code")
        private final String code;

        @b("display")
        @NotNull
        private final DisplayFlag display;

        @b("displayCode")
        private final String displayCode;

        @b("filterCode")
        private final String filterCode;

        @b("hexBackgroundColor")
        private final String hexBackgroundColor;

        @b("name")
        private final String name;

        public Color(String str, String str2, String str3, String str4, String str5, @NotNull DisplayFlag display) {
            Intrinsics.checkNotNullParameter(display, "display");
            this.filterCode = str;
            this.hexBackgroundColor = str2;
            this.displayCode = str3;
            this.name = str4;
            this.code = str5;
            this.display = display;
        }

        public static /* synthetic */ Color copy$default(Color color, String str, String str2, String str3, String str4, String str5, DisplayFlag displayFlag, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = color.filterCode;
            }
            if ((i10 & 2) != 0) {
                str2 = color.hexBackgroundColor;
            }
            String str6 = str2;
            if ((i10 & 4) != 0) {
                str3 = color.displayCode;
            }
            String str7 = str3;
            if ((i10 & 8) != 0) {
                str4 = color.name;
            }
            String str8 = str4;
            if ((i10 & 16) != 0) {
                str5 = color.code;
            }
            String str9 = str5;
            if ((i10 & 32) != 0) {
                displayFlag = color.display;
            }
            return color.copy(str, str6, str7, str8, str9, displayFlag);
        }

        public final String component1() {
            return this.filterCode;
        }

        public final String component2() {
            return this.hexBackgroundColor;
        }

        public final String component3() {
            return this.displayCode;
        }

        public final String component4() {
            return this.name;
        }

        public final String component5() {
            return this.code;
        }

        @NotNull
        public final DisplayFlag component6() {
            return this.display;
        }

        @NotNull
        public final Color copy(String str, String str2, String str3, String str4, String str5, @NotNull DisplayFlag display) {
            Intrinsics.checkNotNullParameter(display, "display");
            return new Color(str, str2, str3, str4, str5, display);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Color)) {
                return false;
            }
            Color color = (Color) obj;
            if (Intrinsics.a(this.filterCode, color.filterCode) && Intrinsics.a(this.hexBackgroundColor, color.hexBackgroundColor) && Intrinsics.a(this.displayCode, color.displayCode) && Intrinsics.a(this.name, color.name) && Intrinsics.a(this.code, color.code) && Intrinsics.a(this.display, color.display)) {
                return true;
            }
            return false;
        }

        public final String getCode() {
            return this.code;
        }

        @NotNull
        public final DisplayFlag getDisplay() {
            return this.display;
        }

        public final String getDisplayCode() {
            return this.displayCode;
        }

        public final String getFilterCode() {
            return this.filterCode;
        }

        public final String getHexBackgroundColor() {
            return this.hexBackgroundColor;
        }

        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2;
            int hashCode3;
            int hashCode4;
            String str = this.filterCode;
            int i10 = 0;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = hashCode * 31;
            String str2 = this.hexBackgroundColor;
            if (str2 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = str2.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            String str3 = this.displayCode;
            if (str3 == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = str3.hashCode();
            }
            int i13 = (i12 + hashCode3) * 31;
            String str4 = this.name;
            if (str4 == null) {
                hashCode4 = 0;
            } else {
                hashCode4 = str4.hashCode();
            }
            int i14 = (i13 + hashCode4) * 31;
            String str5 = this.code;
            if (str5 != null) {
                i10 = str5.hashCode();
            }
            return this.display.hashCode() + ((i14 + i10) * 31);
        }

        @NotNull
        public String toString() {
            return "Color(filterCode=" + this.filterCode + ", hexBackgroundColor=" + this.hexBackgroundColor + ", displayCode=" + this.displayCode + ", name=" + this.name + ", code=" + this.code + ", display=" + this.display + ')';
        }
    }

    /* compiled from: ProductAggregations.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Flag {

        @b("code")
        private final String code;

        /* renamed from: id, reason: collision with root package name */
        @b("id")
        private final Integer f8008id;

        @b("name")
        private final String name;

        public Flag(Integer num, String str, String str2) {
            this.f8008id = num;
            this.name = str;
            this.code = str2;
        }

        public static /* synthetic */ Flag copy$default(Flag flag, Integer num, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                num = flag.f8008id;
            }
            if ((i10 & 2) != 0) {
                str = flag.name;
            }
            if ((i10 & 4) != 0) {
                str2 = flag.code;
            }
            return flag.copy(num, str, str2);
        }

        public final Integer component1() {
            return this.f8008id;
        }

        public final String component2() {
            return this.name;
        }

        public final String component3() {
            return this.code;
        }

        @NotNull
        public final Flag copy(Integer num, String str, String str2) {
            return new Flag(num, str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Flag)) {
                return false;
            }
            Flag flag = (Flag) obj;
            if (Intrinsics.a(this.f8008id, flag.f8008id) && Intrinsics.a(this.name, flag.name) && Intrinsics.a(this.code, flag.code)) {
                return true;
            }
            return false;
        }

        public final String getCode() {
            return this.code;
        }

        public final Integer getId() {
            return this.f8008id;
        }

        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2;
            Integer num = this.f8008id;
            int i10 = 0;
            if (num == null) {
                hashCode = 0;
            } else {
                hashCode = num.hashCode();
            }
            int i11 = hashCode * 31;
            String str = this.name;
            if (str == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = str.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            String str2 = this.code;
            if (str2 != null) {
                i10 = str2.hashCode();
            }
            return i12 + i10;
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder("Flag(id=");
            sb2.append(this.f8008id);
            sb2.append(", name=");
            sb2.append(this.name);
            sb2.append(", code=");
            return androidx.activity.b.h(sb2, this.code, ')');
        }
    }

    /* compiled from: ProductAggregations.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Pld {

        @b("code")
        private final String code;

        @b("displayCode")
        private final String displayCode;

        @b("name")
        private final String name;

        public Pld(String str, String str2, String str3) {
            this.displayCode = str;
            this.name = str2;
            this.code = str3;
        }

        public static /* synthetic */ Pld copy$default(Pld pld, String str, String str2, String str3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = pld.displayCode;
            }
            if ((i10 & 2) != 0) {
                str2 = pld.name;
            }
            if ((i10 & 4) != 0) {
                str3 = pld.code;
            }
            return pld.copy(str, str2, str3);
        }

        public final String component1() {
            return this.displayCode;
        }

        public final String component2() {
            return this.name;
        }

        public final String component3() {
            return this.code;
        }

        @NotNull
        public final Pld copy(String str, String str2, String str3) {
            return new Pld(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Pld)) {
                return false;
            }
            Pld pld = (Pld) obj;
            if (Intrinsics.a(this.displayCode, pld.displayCode) && Intrinsics.a(this.name, pld.name) && Intrinsics.a(this.code, pld.code)) {
                return true;
            }
            return false;
        }

        public final String getCode() {
            return this.code;
        }

        public final String getDisplayCode() {
            return this.displayCode;
        }

        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2;
            String str = this.displayCode;
            int i10 = 0;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = hashCode * 31;
            String str2 = this.name;
            if (str2 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = str2.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            String str3 = this.code;
            if (str3 != null) {
                i10 = str3.hashCode();
            }
            return i12 + i10;
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder("Pld(displayCode=");
            sb2.append(this.displayCode);
            sb2.append(", name=");
            sb2.append(this.name);
            sb2.append(", code=");
            return androidx.activity.b.h(sb2, this.code, ')');
        }
    }

    /* compiled from: ProductAggregations.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Price {

        @b("count")
        private final Integer count;

        @b("from")
        private final Double from;

        @b("key")
        private final String key;

        /* renamed from: to, reason: collision with root package name */
        @b("to")
        private final Double f8009to;

        public Price(String str, Double d5, Double d10, Integer num) {
            this.key = str;
            this.from = d5;
            this.f8009to = d10;
            this.count = num;
        }

        public static /* synthetic */ Price copy$default(Price price, String str, Double d5, Double d10, Integer num, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = price.key;
            }
            if ((i10 & 2) != 0) {
                d5 = price.from;
            }
            if ((i10 & 4) != 0) {
                d10 = price.f8009to;
            }
            if ((i10 & 8) != 0) {
                num = price.count;
            }
            return price.copy(str, d5, d10, num);
        }

        public final String component1() {
            return this.key;
        }

        public final Double component2() {
            return this.from;
        }

        public final Double component3() {
            return this.f8009to;
        }

        public final Integer component4() {
            return this.count;
        }

        @NotNull
        public final Price copy(String str, Double d5, Double d10, Integer num) {
            return new Price(str, d5, d10, num);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Price)) {
                return false;
            }
            Price price = (Price) obj;
            if (Intrinsics.a(this.key, price.key) && Intrinsics.a(this.from, price.from) && Intrinsics.a(this.f8009to, price.f8009to) && Intrinsics.a(this.count, price.count)) {
                return true;
            }
            return false;
        }

        public final Integer getCount() {
            return this.count;
        }

        public final Double getFrom() {
            return this.from;
        }

        public final String getKey() {
            return this.key;
        }

        public final Double getTo() {
            return this.f8009to;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2;
            int hashCode3;
            String str = this.key;
            int i10 = 0;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = hashCode * 31;
            Double d5 = this.from;
            if (d5 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = d5.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            Double d10 = this.f8009to;
            if (d10 == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = d10.hashCode();
            }
            int i13 = (i12 + hashCode3) * 31;
            Integer num = this.count;
            if (num != null) {
                i10 = num.hashCode();
            }
            return i13 + i10;
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder("Price(key=");
            sb2.append(this.key);
            sb2.append(", from=");
            sb2.append(this.from);
            sb2.append(", to=");
            sb2.append(this.f8009to);
            sb2.append(", count=");
            return a.m(sb2, this.count, ')');
        }
    }

    /* compiled from: ProductAggregations.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Rating {

        @b("accumulated")
        private final Integer accumulated;

        @b("count")
        private final Integer count;

        @b("rating")
        private final Double rating;

        public Rating(Double d5, Integer num, Integer num2) {
            this.rating = d5;
            this.accumulated = num;
            this.count = num2;
        }

        public static /* synthetic */ Rating copy$default(Rating rating, Double d5, Integer num, Integer num2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                d5 = rating.rating;
            }
            if ((i10 & 2) != 0) {
                num = rating.accumulated;
            }
            if ((i10 & 4) != 0) {
                num2 = rating.count;
            }
            return rating.copy(d5, num, num2);
        }

        public final Double component1() {
            return this.rating;
        }

        public final Integer component2() {
            return this.accumulated;
        }

        public final Integer component3() {
            return this.count;
        }

        @NotNull
        public final Rating copy(Double d5, Integer num, Integer num2) {
            return new Rating(d5, num, num2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Rating)) {
                return false;
            }
            Rating rating = (Rating) obj;
            if (Intrinsics.a(this.rating, rating.rating) && Intrinsics.a(this.accumulated, rating.accumulated) && Intrinsics.a(this.count, rating.count)) {
                return true;
            }
            return false;
        }

        public final Integer getAccumulated() {
            return this.accumulated;
        }

        public final Integer getCount() {
            return this.count;
        }

        public final Double getRating() {
            return this.rating;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2;
            Double d5 = this.rating;
            int i10 = 0;
            if (d5 == null) {
                hashCode = 0;
            } else {
                hashCode = d5.hashCode();
            }
            int i11 = hashCode * 31;
            Integer num = this.accumulated;
            if (num == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = num.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            Integer num2 = this.count;
            if (num2 != null) {
                i10 = num2.hashCode();
            }
            return i12 + i10;
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder("Rating(rating=");
            sb2.append(this.rating);
            sb2.append(", accumulated=");
            sb2.append(this.accumulated);
            sb2.append(", count=");
            return a.m(sb2, this.count, ')');
        }
    }

    /* compiled from: ProductAggregations.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Size {

        @b("code")
        private final String code;

        @b("displayCode")
        private final String displayCode;

        @b("name")
        private final String name;

        public Size(String str, String str2, String str3) {
            this.displayCode = str;
            this.name = str2;
            this.code = str3;
        }

        public static /* synthetic */ Size copy$default(Size size, String str, String str2, String str3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = size.displayCode;
            }
            if ((i10 & 2) != 0) {
                str2 = size.name;
            }
            if ((i10 & 4) != 0) {
                str3 = size.code;
            }
            return size.copy(str, str2, str3);
        }

        public final String component1() {
            return this.displayCode;
        }

        public final String component2() {
            return this.name;
        }

        public final String component3() {
            return this.code;
        }

        @NotNull
        public final Size copy(String str, String str2, String str3) {
            return new Size(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Size)) {
                return false;
            }
            Size size = (Size) obj;
            if (Intrinsics.a(this.displayCode, size.displayCode) && Intrinsics.a(this.name, size.name) && Intrinsics.a(this.code, size.code)) {
                return true;
            }
            return false;
        }

        public final String getCode() {
            return this.code;
        }

        public final String getDisplayCode() {
            return this.displayCode;
        }

        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2;
            String str = this.displayCode;
            int i10 = 0;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = hashCode * 31;
            String str2 = this.name;
            if (str2 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = str2.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            String str3 = this.code;
            if (str3 != null) {
                i10 = str3.hashCode();
            }
            return i12 + i10;
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder("Size(displayCode=");
            sb2.append(this.displayCode);
            sb2.append(", name=");
            sb2.append(this.name);
            sb2.append(", code=");
            return androidx.activity.b.h(sb2, this.code, ')');
        }
    }

    /* compiled from: ProductAggregations.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Tree {

        @b("categories")
        private final List<TaxonomyItem> categories;

        @b("classes")
        private final List<TaxonomyItem> classes;

        @b("genders")
        private final List<TaxonomyItem> genders;

        @b("subcategories")
        private final List<TaxonomyItem> subcategories;

        /* compiled from: ProductAggregations.kt */
        @Metadata
        /* loaded from: classes.dex */
        public static final class TaxonomyItem {

            /* renamed from: id, reason: collision with root package name */
            @b("id")
            private final Long f8010id;

            @b("name")
            private final String name;

            public TaxonomyItem(Long l10, String str) {
                this.f8010id = l10;
                this.name = str;
            }

            public static /* synthetic */ TaxonomyItem copy$default(TaxonomyItem taxonomyItem, Long l10, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    l10 = taxonomyItem.f8010id;
                }
                if ((i10 & 2) != 0) {
                    str = taxonomyItem.name;
                }
                return taxonomyItem.copy(l10, str);
            }

            public final Long component1() {
                return this.f8010id;
            }

            public final String component2() {
                return this.name;
            }

            @NotNull
            public final TaxonomyItem copy(Long l10, String str) {
                return new TaxonomyItem(l10, str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof TaxonomyItem)) {
                    return false;
                }
                TaxonomyItem taxonomyItem = (TaxonomyItem) obj;
                if (Intrinsics.a(this.f8010id, taxonomyItem.f8010id) && Intrinsics.a(this.name, taxonomyItem.name)) {
                    return true;
                }
                return false;
            }

            public final Long getId() {
                return this.f8010id;
            }

            public final String getName() {
                return this.name;
            }

            public int hashCode() {
                int hashCode;
                Long l10 = this.f8010id;
                int i10 = 0;
                if (l10 == null) {
                    hashCode = 0;
                } else {
                    hashCode = l10.hashCode();
                }
                int i11 = hashCode * 31;
                String str = this.name;
                if (str != null) {
                    i10 = str.hashCode();
                }
                return i11 + i10;
            }

            @NotNull
            public String toString() {
                StringBuilder sb2 = new StringBuilder("TaxonomyItem(id=");
                sb2.append(this.f8010id);
                sb2.append(", name=");
                return androidx.activity.b.h(sb2, this.name, ')');
            }
        }

        public Tree(List<TaxonomyItem> list, List<TaxonomyItem> list2, List<TaxonomyItem> list3, List<TaxonomyItem> list4) {
            this.categories = list;
            this.classes = list2;
            this.genders = list3;
            this.subcategories = list4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Tree copy$default(Tree tree, List list, List list2, List list3, List list4, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = tree.categories;
            }
            if ((i10 & 2) != 0) {
                list2 = tree.classes;
            }
            if ((i10 & 4) != 0) {
                list3 = tree.genders;
            }
            if ((i10 & 8) != 0) {
                list4 = tree.subcategories;
            }
            return tree.copy(list, list2, list3, list4);
        }

        public final List<TaxonomyItem> component1() {
            return this.categories;
        }

        public final List<TaxonomyItem> component2() {
            return this.classes;
        }

        public final List<TaxonomyItem> component3() {
            return this.genders;
        }

        public final List<TaxonomyItem> component4() {
            return this.subcategories;
        }

        @NotNull
        public final Tree copy(List<TaxonomyItem> list, List<TaxonomyItem> list2, List<TaxonomyItem> list3, List<TaxonomyItem> list4) {
            return new Tree(list, list2, list3, list4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Tree)) {
                return false;
            }
            Tree tree = (Tree) obj;
            if (Intrinsics.a(this.categories, tree.categories) && Intrinsics.a(this.classes, tree.classes) && Intrinsics.a(this.genders, tree.genders) && Intrinsics.a(this.subcategories, tree.subcategories)) {
                return true;
            }
            return false;
        }

        public final List<TaxonomyItem> getCategories() {
            return this.categories;
        }

        public final List<TaxonomyItem> getClasses() {
            return this.classes;
        }

        public final List<TaxonomyItem> getGenders() {
            return this.genders;
        }

        public final List<TaxonomyItem> getSubcategories() {
            return this.subcategories;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2;
            int hashCode3;
            List<TaxonomyItem> list = this.categories;
            int i10 = 0;
            if (list == null) {
                hashCode = 0;
            } else {
                hashCode = list.hashCode();
            }
            int i11 = hashCode * 31;
            List<TaxonomyItem> list2 = this.classes;
            if (list2 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = list2.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            List<TaxonomyItem> list3 = this.genders;
            if (list3 == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = list3.hashCode();
            }
            int i13 = (i12 + hashCode3) * 31;
            List<TaxonomyItem> list4 = this.subcategories;
            if (list4 != null) {
                i10 = list4.hashCode();
            }
            return i13 + i10;
        }

        @NotNull
        public String toString() {
            StringBuilder sb2 = new StringBuilder("Tree(categories=");
            sb2.append(this.categories);
            sb2.append(", classes=");
            sb2.append(this.classes);
            sb2.append(", genders=");
            sb2.append(this.genders);
            sb2.append(", subcategories=");
            return x.j(sb2, this.subcategories, ')');
        }
    }

    public ProductAggregations(List<Color> list, List<Flag> list2, List<Pld> list3, List<Price> list4, List<Rating> list5, List<Size> list6, Tree tree) {
        this.colors = list;
        this.flags = list2;
        this.plds = list3;
        this.prices = list4;
        this.ratings = list5;
        this.sizes = list6;
        this.tree = tree;
    }

    public static /* synthetic */ ProductAggregations copy$default(ProductAggregations productAggregations, List list, List list2, List list3, List list4, List list5, List list6, Tree tree, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = productAggregations.colors;
        }
        if ((i10 & 2) != 0) {
            list2 = productAggregations.flags;
        }
        List list7 = list2;
        if ((i10 & 4) != 0) {
            list3 = productAggregations.plds;
        }
        List list8 = list3;
        if ((i10 & 8) != 0) {
            list4 = productAggregations.prices;
        }
        List list9 = list4;
        if ((i10 & 16) != 0) {
            list5 = productAggregations.ratings;
        }
        List list10 = list5;
        if ((i10 & 32) != 0) {
            list6 = productAggregations.sizes;
        }
        List list11 = list6;
        if ((i10 & 64) != 0) {
            tree = productAggregations.tree;
        }
        return productAggregations.copy(list, list7, list8, list9, list10, list11, tree);
    }

    public final List<Color> component1() {
        return this.colors;
    }

    public final List<Flag> component2() {
        return this.flags;
    }

    public final List<Pld> component3() {
        return this.plds;
    }

    public final List<Price> component4() {
        return this.prices;
    }

    public final List<Rating> component5() {
        return this.ratings;
    }

    public final List<Size> component6() {
        return this.sizes;
    }

    public final Tree component7() {
        return this.tree;
    }

    @NotNull
    public final ProductAggregations copy(List<Color> list, List<Flag> list2, List<Pld> list3, List<Price> list4, List<Rating> list5, List<Size> list6, Tree tree) {
        return new ProductAggregations(list, list2, list3, list4, list5, list6, tree);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductAggregations)) {
            return false;
        }
        ProductAggregations productAggregations = (ProductAggregations) obj;
        if (Intrinsics.a(this.colors, productAggregations.colors) && Intrinsics.a(this.flags, productAggregations.flags) && Intrinsics.a(this.plds, productAggregations.plds) && Intrinsics.a(this.prices, productAggregations.prices) && Intrinsics.a(this.ratings, productAggregations.ratings) && Intrinsics.a(this.sizes, productAggregations.sizes) && Intrinsics.a(this.tree, productAggregations.tree)) {
            return true;
        }
        return false;
    }

    public final List<Color> getColors() {
        return this.colors;
    }

    public final List<Flag> getFlags() {
        return this.flags;
    }

    public final List<Pld> getPlds() {
        return this.plds;
    }

    public final List<Price> getPrices() {
        return this.prices;
    }

    public final List<Rating> getRatings() {
        return this.ratings;
    }

    public final List<Size> getSizes() {
        return this.sizes;
    }

    public final Tree getTree() {
        return this.tree;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        List<Color> list = this.colors;
        int i10 = 0;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        int i11 = hashCode * 31;
        List<Flag> list2 = this.flags;
        if (list2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = list2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        List<Pld> list3 = this.plds;
        if (list3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = list3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        List<Price> list4 = this.prices;
        if (list4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = list4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        List<Rating> list5 = this.ratings;
        if (list5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = list5.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        List<Size> list6 = this.sizes;
        if (list6 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = list6.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        Tree tree = this.tree;
        if (tree != null) {
            i10 = tree.hashCode();
        }
        return i16 + i10;
    }

    @NotNull
    public String toString() {
        return "ProductAggregations(colors=" + this.colors + ", flags=" + this.flags + ", plds=" + this.plds + ", prices=" + this.prices + ", ratings=" + this.ratings + ", sizes=" + this.sizes + ", tree=" + this.tree + ')';
    }
}
