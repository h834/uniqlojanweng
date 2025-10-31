package r0;

import android.os.LocaleList;
import androidx.annotation.NonNull;
import java.util.Locale;

/* compiled from: LocaleListCompat.java */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: b, reason: collision with root package name */
    public static final h f28961b = new h(new j(b.a(new Locale[0])));

    /* renamed from: a, reason: collision with root package name */
    public final i f28962a;

    /* compiled from: LocaleListCompat.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public static final Locale[] f28963a = {new Locale("en", "XA"), new Locale("ar", "XB")};

        public static Locale a(String str) {
            return Locale.forLanguageTag(str);
        }

        public static boolean b(@NonNull Locale locale, @NonNull Locale locale2) {
            boolean z10;
            boolean z11;
            if (locale.equals(locale2)) {
                return true;
            }
            if (!locale.getLanguage().equals(locale2.getLanguage())) {
                return false;
            }
            Locale[] localeArr = f28963a;
            int length = localeArr.length;
            int i10 = 0;
            while (true) {
                if (i10 < length) {
                    if (localeArr[i10].equals(locale)) {
                        z10 = true;
                        break;
                    }
                    i10++;
                } else {
                    z10 = false;
                    break;
                }
            }
            if (!z10) {
                int length2 = localeArr.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length2) {
                        if (localeArr[i11].equals(locale2)) {
                            z11 = true;
                            break;
                        }
                        i11++;
                    } else {
                        z11 = false;
                        break;
                    }
                }
                if (!z11) {
                    String c10 = t0.c.c(t0.c.a(t0.c.b(locale)));
                    if (c10.isEmpty()) {
                        String country = locale.getCountry();
                        if (country.isEmpty() || country.equals(locale2.getCountry())) {
                            return true;
                        }
                        return false;
                    }
                    return c10.equals(t0.c.c(t0.c.a(t0.c.b(locale2))));
                }
            }
            return false;
        }
    }

    /* compiled from: LocaleListCompat.java */
    /* loaded from: classes.dex */
    public static class b {
        public static LocaleList a(Locale... localeArr) {
            return new LocaleList(localeArr);
        }

        public static LocaleList b() {
            return LocaleList.getAdjustedDefault();
        }

        public static LocaleList c() {
            return LocaleList.getDefault();
        }
    }

    public h(j jVar) {
        this.f28962a = jVar;
    }

    @NonNull
    public static h a(String str) {
        if (str != null && !str.isEmpty()) {
            String[] split = str.split(",", -1);
            int length = split.length;
            Locale[] localeArr = new Locale[length];
            for (int i10 = 0; i10 < length; i10++) {
                localeArr[i10] = a.a(split[i10]);
            }
            return new h(new j(b.a(localeArr)));
        }
        return f28961b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            if (this.f28962a.equals(((h) obj).f28962a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f28962a.hashCode();
    }

    @NonNull
    public final String toString() {
        return this.f28962a.toString();
    }
}
