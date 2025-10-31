package an;

import cn.b;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DateUtil.kt */
/* loaded from: classes2.dex */
public final class o {
    public static final String a(String str, String str2) {
        String str3;
        b.c cVar = b.c.f7565a;
        if (Intrinsics.a(cVar, cVar)) {
            str3 = "uniqlo";
        } else {
            str3 = "uniqlo_testing";
        }
        return a0.f.n(new Object[]{str3, str2, str}, 3, "%s_%s%s", "format(...)");
    }

    public static final String b(String str, String str2) {
        String str3;
        b.c cVar = b.c.f7565a;
        if (Intrinsics.a(cVar, cVar)) {
            str3 = "https://www.uniqlo.com";
        } else {
            str3 = "https://prodtest.uniqlo.com";
        }
        return a0.f.n(new Object[]{str3, str, str2}, 3, "%s/%s/%s/navigation/bodygram.html", "format(...)");
    }

    public static final yr.d c(Function1 function1) {
        return yr.e.a(new b0(function1));
    }

    public static final String d(String str, String str2, boolean z10) {
        String str3;
        if (z10) {
            str3 = "https://www.plst.com";
        } else {
            str3 = "https://www.uniqlo.com";
        }
        return a0.f.n(new Object[]{str3, str, str2}, 3, "%s/%s/%s/size/alterations.html", "format(...)");
    }

    public static int e(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter("yyyy-MM-dd HH:mm:ss", "dateFormat");
        Date parse = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).parse(str);
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        if (parse != null) {
            calendar.setTime(parse);
        }
        return calendar.get(11);
    }

    public static int f(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter("yyyy-MM-dd HH:mm:ss", "dateFormat");
        Date parse = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).parse(str);
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        if (parse != null) {
            calendar.setTime(parse);
        }
        return calendar.get(12);
    }

    @NotNull
    public static final String g(long j10) {
        String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(j10));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }
}
