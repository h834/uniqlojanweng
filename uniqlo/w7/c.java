package w7;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.a1;

/* compiled from: ApiParameter.kt */
/* loaded from: classes.dex */
public final class c implements b {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f34069a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f34070b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final a1 f34071c;

    public c(@NotNull String defaultBrand, @NotNull String defaultRegion, @NotNull a1 regionPreferences) {
        Intrinsics.checkNotNullParameter(defaultBrand, "defaultBrand");
        Intrinsics.checkNotNullParameter(defaultRegion, "defaultRegion");
        Intrinsics.checkNotNullParameter(regionPreferences, "regionPreferences");
        this.f34069a = defaultBrand;
        this.f34070b = defaultRegion;
        this.f34071c = regionPreferences;
    }

    @Override // w7.b
    @NotNull
    public final String B0() {
        return this.f34071c.b(this.f34070b);
    }

    @Override // w7.b
    @NotNull
    public final String a() {
        return this.f34069a;
    }

    @Override // w7.b
    @NotNull
    public final String b(boolean z10) {
        if (z10) {
            return "RS";
        }
        return "SP";
    }

    @Override // w7.b
    @NotNull
    public final String getLocale() {
        String language = Locale.getDefault().getLanguage();
        String B0 = B0();
        int hashCode = B0.hashCode();
        if (hashCode != 3166) {
            if (hashCode != 3355) {
                if (hashCode != 3398) {
                    if (hashCode != 3576) {
                        if (hashCode != 3700) {
                            if (hashCode == 3768 && B0.equals("vn")) {
                                if (!Intrinsics.a(language, "vi")) {
                                    language = Locale.ENGLISH.getLanguage();
                                }
                            }
                            language = Locale.ENGLISH.getLanguage();
                        } else {
                            if (B0.equals("th")) {
                                if (!Intrinsics.a(language, "th")) {
                                    language = Locale.ENGLISH.getLanguage();
                                }
                            }
                            language = Locale.ENGLISH.getLanguage();
                        }
                    } else {
                        if (B0.equals("ph")) {
                            language = Locale.ENGLISH.getLanguage();
                        }
                        language = Locale.ENGLISH.getLanguage();
                    }
                } else {
                    if (B0.equals("jp")) {
                        language = Locale.JAPANESE.getLanguage();
                    }
                    language = Locale.ENGLISH.getLanguage();
                }
            } else {
                if (B0.equals("id")) {
                    language = Intrinsics.a(language, "in") ? "id" : Locale.ENGLISH.getLanguage();
                }
                language = Locale.ENGLISH.getLanguage();
            }
        } else {
            if (B0.equals("ca")) {
                if (!Intrinsics.a(language, Locale.FRANCE.getLanguage())) {
                    language = Locale.ENGLISH.getLanguage();
                }
            }
            language = Locale.ENGLISH.getLanguage();
        }
        Intrinsics.checkNotNullExpressionValue(language, "let(...)");
        return language;
    }
}
