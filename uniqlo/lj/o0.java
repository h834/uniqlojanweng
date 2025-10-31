package lj;

import android.content.Context;
import com.fastretailing.data.product.entity.ProductFlags;
import com.uniqlo.sg.catalogue.R;
import java.math.BigInteger;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.regex.Matcher;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import yr.h;

/* compiled from: StringExt.kt */
/* loaded from: classes2.dex */
public final class o0 {
    public static final String a(String str) {
        boolean z10;
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10 && !kotlin.text.n.p(str, "https:")) {
            if (kotlin.text.n.p(str, "http:")) {
                return kotlin.text.n.n(str, "http:", "https:");
            }
            return "https:".concat(str);
        }
        return str;
    }

    @NotNull
    public static final String b(@NotNull String str, @NotNull String... input) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        return ag.x.h(str, " ", zr.m.j(input, " ", null, null, 62));
    }

    @NotNull
    public static final String c(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String bigInteger = new BigInteger(str, 16).toString(2);
        Intrinsics.checkNotNullExpressionValue(bigInteger, "toString(...)");
        return kotlin.text.r.D(bigInteger, 96);
    }

    @NotNull
    public static final String d(@NotNull String input, @NotNull Regex regex) {
        kotlin.text.c cVar;
        Intrinsics.checkNotNullParameter(input, "<this>");
        Intrinsics.checkNotNullParameter(regex, "regex");
        Regex.a aVar = Regex.f21823b;
        Intrinsics.checkNotNullParameter(input, "input");
        Matcher matcher = regex.f21824a.matcher(input);
        Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
        if (!matcher.find(0)) {
            cVar = null;
        } else {
            cVar = new kotlin.text.c(matcher, input);
        }
        if (cVar != null) {
            String group = cVar.f21835a.group();
            Intrinsics.checkNotNullExpressionValue(group, "group(...)");
            if (group != null) {
                return group;
            }
        }
        return "";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final String e(@NotNull String str, @NotNull ProductFlags.NameWording nameWording, @NotNull Context context) {
        String month;
        String str2;
        String month2;
        String str3;
        String month3;
        String str4;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(nameWording, "nameWording");
        Intrinsics.checkNotNullParameter(context, "context");
        String str5 = null;
        switch (str.hashCode()) {
            case -2140160016:
                if (str.equals("text_csoon_early")) {
                    ProductFlags.Substitutions substitutions = nameWording.getSubstitutions();
                    if (substitutions == null || (month = substitutions.getMonth()) == null) {
                        return null;
                    }
                    return context.getString(R.string.text_csoon_early, month);
                }
                return "";
            case -1104429943:
                if (str.equals("text_limited_offer_until_date")) {
                    Object[] objArr = new Object[2];
                    ProductFlags.Substitutions substitutions2 = nameWording.getSubstitutions();
                    if (substitutions2 != null) {
                        str2 = substitutions2.getDate();
                    } else {
                        str2 = null;
                    }
                    objArr[0] = str2;
                    ProductFlags.Substitutions substitutions3 = nameWording.getSubstitutions();
                    if (substitutions3 != null) {
                        str5 = substitutions3.getFlagName();
                    }
                    objArr[1] = str5;
                    return context.getString(R.string.text_limited_offer_until_date, objArr);
                }
                return "";
            case -529592811:
                if (str.equals("text_csoon_mid")) {
                    ProductFlags.Substitutions substitutions4 = nameWording.getSubstitutions();
                    if (substitutions4 == null || (month2 = substitutions4.getMonth()) == null) {
                        return null;
                    }
                    return context.getString(R.string.text_csoon_mid, month2);
                }
                return "";
            case -430467844:
                if (str.equals("text_app_membership_exclusive_limited_offer_until")) {
                    Object[] objArr2 = new Object[2];
                    ProductFlags.Substitutions substitutions5 = nameWording.getSubstitutions();
                    if (substitutions5 != null) {
                        str3 = substitutions5.getDate();
                    } else {
                        str3 = null;
                    }
                    objArr2[0] = str3;
                    ProductFlags.Substitutions substitutions6 = nameWording.getSubstitutions();
                    if (substitutions6 != null) {
                        str5 = substitutions6.getFlagName();
                    }
                    objArr2[1] = str5;
                    return context.getString(R.string.text_app_membership_exclusive_limited_offer_until, objArr2);
                }
                return "";
            case 762455161:
                if (str.equals("text_csoon_late")) {
                    ProductFlags.Substitutions substitutions7 = nameWording.getSubstitutions();
                    if (substitutions7 == null || (month3 = substitutions7.getMonth()) == null) {
                        return null;
                    }
                    return context.getString(R.string.text_csoon_late, month3);
                }
                return "";
            case 1052275120:
                if (str.equals("text_online_store_exclusive_limited_offer_until_date")) {
                    Object[] objArr3 = new Object[2];
                    ProductFlags.Substitutions substitutions8 = nameWording.getSubstitutions();
                    if (substitutions8 != null) {
                        str4 = substitutions8.getDate();
                    } else {
                        str4 = null;
                    }
                    objArr3[0] = str4;
                    ProductFlags.Substitutions substitutions9 = nameWording.getSubstitutions();
                    if (substitutions9 != null) {
                        str5 = substitutions9.getFlagName();
                    }
                    objArr3[1] = str5;
                    return context.getString(R.string.text_online_store_exclusive_limited_offer_until_date, objArr3);
                }
                return "";
            default:
                return "";
        }
    }

    public static final boolean f(CharSequence charSequence) {
        boolean z10;
        if (charSequence != null && charSequence.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        return !z10;
    }

    public static final boolean g(String str) {
        if (f(str)) {
            Intrinsics.c(str);
            if (str.length() <= 13) {
                return true;
            }
        }
        return false;
    }

    public static final boolean h(@NotNull String str) {
        boolean z10;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            new BigInteger(str, 16);
            z10 = true;
        } catch (NumberFormatException unused) {
            z10 = false;
        }
        if (z10 && kotlin.text.n.p(c(str), "00000000101100") && str.length() == 24) {
            return true;
        }
        return false;
    }

    public static final String i(@NotNull String str) {
        boolean z10;
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return null;
        }
        return str;
    }

    @NotNull
    public static final String j(@NotNull String str, @NotNull String str2) {
        ag.x.l(str, "<this>", "HH:mm", "inputFormat", str2, "outputFormat");
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm", Locale.ENGLISH);
            Date parse = simpleDateFormat.parse(str);
            if (parse != null) {
                simpleDateFormat.applyPattern(str2);
                String format = simpleDateFormat.format(parse);
                Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                return format;
            }
            return str;
        } catch (Exception unused) {
            return str;
        }
    }

    @NotNull
    public static final String k(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new Regex("[^0-9-]").replace(str, "");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Long l(String str) {
        Throwable th2;
        Long l10;
        Object a10;
        try {
            h.a aVar = yr.h.f37737b;
        } catch (Throwable th3) {
            th2 = th3;
            l10 = null;
        }
        if (!f(str)) {
            return null;
        }
        Intrinsics.c(str);
        l10 = Long.valueOf(Long.parseLong(str));
        try {
            a10 = Unit.f21786a;
        } catch (Throwable th4) {
            th2 = th4;
            h.a aVar2 = yr.h.f37737b;
            a10 = yr.i.a(th2);
            if (yr.h.a(a10) == null) {
            }
        }
        if (yr.h.a(a10) == null) {
            return null;
        }
        return l10;
    }
}
