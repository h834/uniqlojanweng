package ol;

import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.b0;
import zr.z;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: NewOnboarding.kt */
/* loaded from: classes2.dex */
public final class a {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;

    @NotNull
    public static final C0344a Companion;

    @NotNull
    private static List<? extends a> allNewOnboardings;

    @NotNull
    private final String gaLabel;
    private final int message;
    private final int option;
    public static final a GENDER = new a("GENDER", 0, R.string.text_personalization_onboarding_select_multiple_option_gender_title_01, R.string.text_personalization_onboarding_select_multiple_option_gender_title_02, "gender");
    public static final a CATEGORY = new a("CATEGORY", 1, R.string.text_personalization_onboarding_select_multiple_option_category_title_01, R.string.text_personalization_onboarding_select_multiple_option_category_title_02, "category");
    public static final a FASHION_TASTE = new a("FASHION_TASTE", 2, R.string.text_personalization_onboarding_select_multiple_option_style_title_01, R.string.text_personalization_onboarding_select_multiple_option_style_title_02, "fashion_taste");
    public static final a NOTIFICATION = new a("NOTIFICATION", 3, R.string.text_personalization_onboarding_turn_on_push_notification_title, R.string.text_personalization_onboarding_turn_on_push_notification_title, "push_notification");

    /* compiled from: NewOnboarding.kt */
    /* renamed from: ol.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0344a {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: NewOnboarding.kt */
        /* renamed from: ol.a$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class EnumC0345a {
            private static final /* synthetic */ fs.a $ENTRIES;
            private static final /* synthetic */ EnumC0345a[] $VALUES;

            @NotNull
            private final String gaLabel;
            private final int type;
            public static final EnumC0345a OUTERWEAR = new EnumC0345a("OUTERWEAR", 0, R.string.text_personalization_onboarding_select_category_outerwear, "outer");
            public static final EnumC0345a TOPS = new EnumC0345a("TOPS", 1, R.string.text_personalization_onboarding_select_category_tops, "tops");
            public static final EnumC0345a BOTTOMS = new EnumC0345a("BOTTOMS", 2, R.string.text_personalization_onboarding_select_category_bottoms, "bottoms");
            public static final EnumC0345a DRESSES_AND_SKIRT = new EnumC0345a("DRESSES_AND_SKIRT", 3, R.string.text_personalization_onboarding_select_category_dresses_and_skirts, "dresses");
            public static final EnumC0345a INNERWEAR_AND_UNDERWEAR = new EnumC0345a("INNERWEAR_AND_UNDERWEAR", 4, R.string.text_personalization_onboarding_select_category_innerwear_and_underwear, "innerwear");
            public static final EnumC0345a LOUNGEWEAR_AND_HOME = new EnumC0345a("LOUNGEWEAR_AND_HOME", 5, R.string.text_personalization_onboarding_select_category_loungewear_and_home, "loungewear");
            public static final EnumC0345a SPORT_UTILITY_WEAR = new EnumC0345a("SPORT_UTILITY_WEAR", 6, R.string.text_personalization_onboarding_select_category_sport_utility_wear, "sport_utility");
            public static final EnumC0345a ACCESSORIES = new EnumC0345a("ACCESSORIES", 7, R.string.text_personalization_onboarding_select_category_accessories, "accessories");
            public static final EnumC0345a MATERNITY_CLOTHES = new EnumC0345a("MATERNITY_CLOTHES", 8, R.string.text_personalization_onboarding_select_category_maternity_clothes, "maternity");
            public static final EnumC0345a LOUNGEWEAR = new EnumC0345a("LOUNGEWEAR", 9, R.string.text_personalization_onboarding_select_category_sweaters_cardigans, "loungewear");

            private static final /* synthetic */ EnumC0345a[] $values() {
                return new EnumC0345a[]{OUTERWEAR, TOPS, BOTTOMS, DRESSES_AND_SKIRT, INNERWEAR_AND_UNDERWEAR, LOUNGEWEAR_AND_HOME, SPORT_UTILITY_WEAR, ACCESSORIES, MATERNITY_CLOTHES, LOUNGEWEAR};
            }

            static {
                EnumC0345a[] $values = $values();
                $VALUES = $values;
                $ENTRIES = fs.b.a($values);
            }

            private EnumC0345a(String str, int i10, int i11, String str2) {
                this.type = i11;
                this.gaLabel = str2;
            }

            @NotNull
            public static fs.a<EnumC0345a> getEntries() {
                return $ENTRIES;
            }

            public static EnumC0345a valueOf(String str) {
                return (EnumC0345a) Enum.valueOf(EnumC0345a.class, str);
            }

            public static EnumC0345a[] values() {
                return (EnumC0345a[]) $VALUES.clone();
            }

            @NotNull
            public final String getGaLabel() {
                return this.gaLabel;
            }

            public final int getType() {
                return this.type;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: NewOnboarding.kt */
        /* renamed from: ol.a$a$b */
        /* loaded from: classes2.dex */
        public static final class b {
            private static final /* synthetic */ fs.a $ENTRIES;
            private static final /* synthetic */ b[] $VALUES;

            @NotNull
            private final String gaLabel;
            private final int img;
            private final int type;
            public static final b WOMEN_CLEAN = new b("WOMEN_CLEAN", 0, R.string.text_personalization_onboarding_select_style_clean, R.drawable.women_fashion_clean, "clean");
            public static final b WOMEN_CUTE = new b("WOMEN_CUTE", 1, R.string.text_personalization_onboarding_select_style_cute, R.drawable.women_fashion_cute, "cute");
            public static final b WOMEN_CASUAL = new b("WOMEN_CASUAL", 2, R.string.text_personalization_onboarding_select_style_casual, R.drawable.women_fashion_casual, "casual");
            public static final b WOMEN_ACTIVE = new b("WOMEN_ACTIVE", 3, R.string.text_personalization_onboarding_select_style_active, R.drawable.women_fashion_active, "active");
            public static final b WOMEN_LOUNGE = new b("WOMEN_LOUNGE", 4, R.string.text_personalization_onboarding_select_style_lounge, R.drawable.women_fashion_lounge, "lounge");
            public static final b WOMEN_GRAPHIC_AND_LOGOS = new b("WOMEN_GRAPHIC_AND_LOGOS", 5, R.string.text_personalization_onboarding_select_style_graphic_logos, R.drawable.women_fashion_graphic, "graphic_logos");
            public static final b MEN_CLEAN = new b("MEN_CLEAN", 6, R.string.text_personalization_onboarding_select_style_clean, R.drawable.men_fashion_clean, "clean");
            public static final b MEN_CASUAL = new b("MEN_CASUAL", 7, R.string.text_personalization_onboarding_select_style_casual, R.drawable.men_fashion_casual, "casual");
            public static final b MEN_ACTIVE = new b("MEN_ACTIVE", 8, R.string.text_personalization_onboarding_select_style_active, R.drawable.men_fashion_active, "active");
            public static final b MEN_LOUNGE = new b("MEN_LOUNGE", 9, R.string.text_personalization_onboarding_select_style_lounge, R.drawable.men_fashion_lounge, "lounge");
            public static final b MEN_GRAPHIC_AND_LOGOS = new b("MEN_GRAPHIC_AND_LOGOS", 10, R.string.text_personalization_onboarding_select_style_graphic_logos, R.drawable.men_fashion_graphic, "graphic_logos");

            private static final /* synthetic */ b[] $values() {
                return new b[]{WOMEN_CLEAN, WOMEN_CUTE, WOMEN_CASUAL, WOMEN_ACTIVE, WOMEN_LOUNGE, WOMEN_GRAPHIC_AND_LOGOS, MEN_CLEAN, MEN_CASUAL, MEN_ACTIVE, MEN_LOUNGE, MEN_GRAPHIC_AND_LOGOS};
            }

            static {
                b[] $values = $values();
                $VALUES = $values;
                $ENTRIES = fs.b.a($values);
            }

            private b(String str, int i10, int i11, int i12, String str2) {
                this.type = i11;
                this.img = i12;
                this.gaLabel = str2;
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
            public final String getGaLabel() {
                return this.gaLabel;
            }

            public final int getImg() {
                return this.img;
            }

            public final int getType() {
                return this.type;
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: NewOnboarding.kt */
        /* renamed from: ol.a$a$c */
        /* loaded from: classes2.dex */
        public static final class c {
            private static final /* synthetic */ fs.a $ENTRIES;
            private static final /* synthetic */ c[] $VALUES;

            @NotNull
            private final String gaLabel;
            private final int type;
            public static final c WOMEN = new c("WOMEN", 0, R.string.text_personalization_onboarding_select_gender_women, "women");
            public static final c MEN = new c("MEN", 1, R.string.text_personalization_onboarding_select_gender_men, "men");
            public static final c KIDS = new c("KIDS", 2, R.string.text_personalization_onboarding_select_gender_kids, "kids");
            public static final c BABY = new c("BABY", 3, R.string.text_personalization_onboarding_select_gender_baby, "baby");

            private static final /* synthetic */ c[] $values() {
                return new c[]{WOMEN, MEN, KIDS, BABY};
            }

            static {
                c[] $values = $values();
                $VALUES = $values;
                $ENTRIES = fs.b.a($values);
            }

            private c(String str, int i10, int i11, String str2) {
                this.type = i11;
                this.gaLabel = str2;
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

            @NotNull
            public final String getGaLabel() {
                return this.gaLabel;
            }

            public final int getType() {
                return this.type;
            }
        }

        public static HashMap a() {
            HashMap hashMap = new HashMap();
            EnumC0345a enumC0345a = EnumC0345a.OUTERWEAR;
            EnumC0345a enumC0345a2 = EnumC0345a.TOPS;
            EnumC0345a enumC0345a3 = EnumC0345a.BOTTOMS;
            EnumC0345a enumC0345a4 = EnumC0345a.DRESSES_AND_SKIRT;
            EnumC0345a enumC0345a5 = EnumC0345a.INNERWEAR_AND_UNDERWEAR;
            EnumC0345a enumC0345a6 = EnumC0345a.LOUNGEWEAR_AND_HOME;
            EnumC0345a enumC0345a7 = EnumC0345a.SPORT_UTILITY_WEAR;
            EnumC0345a enumC0345a8 = EnumC0345a.ACCESSORIES;
            hashMap.put("WOMEN", new ol.b(zr.p.e(enumC0345a, enumC0345a2, enumC0345a3, enumC0345a4, enumC0345a5, enumC0345a6, enumC0345a7, enumC0345a8, EnumC0345a.MATERNITY_CLOTHES), zr.p.e(b.WOMEN_CLEAN, b.WOMEN_CUTE, b.WOMEN_CASUAL, b.WOMEN_ACTIVE, b.WOMEN_LOUNGE, b.WOMEN_GRAPHIC_AND_LOGOS)));
            hashMap.put("MEN", new ol.b(zr.p.e(enumC0345a, enumC0345a2, enumC0345a3, enumC0345a5, enumC0345a6, enumC0345a7, enumC0345a8), zr.p.e(b.MEN_CLEAN, b.MEN_CASUAL, b.MEN_ACTIVE, b.MEN_LOUNGE, b.MEN_GRAPHIC_AND_LOGOS)));
            EnumC0345a enumC0345a9 = EnumC0345a.LOUNGEWEAR;
            List e10 = zr.p.e(enumC0345a, enumC0345a2, enumC0345a3, enumC0345a4, enumC0345a5, enumC0345a9, enumC0345a7, enumC0345a8);
            b0 b0Var = b0.f39229a;
            hashMap.put("KIDS", new ol.b(e10, b0Var));
            hashMap.put("BABY", new ol.b(zr.p.e(enumC0345a, enumC0345a2, enumC0345a3, enumC0345a4, enumC0345a5, enumC0345a9, enumC0345a8), b0Var));
            return hashMap;
        }

        @NotNull
        public static ArrayList b(@NotNull c gender) {
            List<b> list;
            Intrinsics.checkNotNullParameter(gender, "gender");
            ArrayList arrayList = new ArrayList();
            ol.b bVar = (ol.b) a().get(gender.name());
            if (bVar != null && (list = bVar.f26642b) != null) {
                arrayList.addAll(z.O(list));
            }
            return arrayList;
        }
    }

    private static final /* synthetic */ a[] $values() {
        return new a[]{GENDER, CATEGORY, FASHION_TASTE, NOTIFICATION};
    }

    static {
        a[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new C0344a();
        allNewOnboardings = b0.f39229a;
    }

    private a(String str, int i10, int i11, int i12, String str2) {
        this.message = i11;
        this.option = i12;
        this.gaLabel = str2;
    }

    @NotNull
    public static fs.a<a> getEntries() {
        return $ENTRIES;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }

    @NotNull
    public final String getGaLabel() {
        return this.gaLabel;
    }

    public final int getMessage() {
        return this.message;
    }

    public final int getOption() {
        return this.option;
    }
}
