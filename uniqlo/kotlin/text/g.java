package kotlin.text;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.z;

/* compiled from: Indent.kt */
/* loaded from: classes2.dex */
public class g extends e {
    @NotNull
    public static final String b(@NotNull String str) {
        Comparable comparable;
        int i10;
        boolean z10;
        String invoke;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter("", "newIndent");
        List<String> B = r.B(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : B) {
            if (true ^ n.k((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(zr.q.i(arrayList));
        Iterator it = arrayList.iterator();
        while (true) {
            int i11 = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length = str2.length();
            while (true) {
                if (i11 < length) {
                    if (!CharsKt__CharJVMKt.a(str2.charAt(i11))) {
                        break;
                    }
                    i11++;
                } else {
                    i11 = -1;
                    break;
                }
            }
            if (i11 == -1) {
                i11 = str2.length();
            }
            arrayList2.add(Integer.valueOf(i11));
        }
        Intrinsics.checkNotNullParameter(arrayList2, "<this>");
        Iterator it2 = arrayList2.iterator();
        if (!it2.hasNext()) {
            comparable = null;
        } else {
            comparable = (Comparable) it2.next();
            while (it2.hasNext()) {
                Comparable comparable2 = (Comparable) it2.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        }
        Integer num = (Integer) comparable;
        if (num != null) {
            i10 = num.intValue();
        } else {
            i10 = 0;
        }
        int size = (B.size() * 0) + str.length();
        f fVar = f.f21841a;
        int d5 = zr.p.d(B);
        ArrayList arrayList3 = new ArrayList();
        int i12 = 0;
        for (Object obj2 : B) {
            int i13 = i12 + 1;
            if (i12 >= 0) {
                String str3 = (String) obj2;
                if ((i12 == 0 || i12 == d5) && n.k(str3)) {
                    str3 = null;
                } else {
                    Intrinsics.checkNotNullParameter(str3, "<this>");
                    if (i10 >= 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        int length2 = str3.length();
                        if (i10 <= length2) {
                            length2 = i10;
                        }
                        String substring = str3.substring(length2);
                        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                        if (substring != null && (invoke = fVar.invoke(substring)) != null) {
                            str3 = invoke;
                        }
                    } else {
                        throw new IllegalArgumentException(androidx.activity.b.c("Requested character count ", i10, " is less than zero.").toString());
                    }
                }
                if (str3 != null) {
                    arrayList3.add(str3);
                }
                i12 = i13;
            } else {
                zr.p.h();
                throw null;
            }
        }
        StringBuilder sb2 = new StringBuilder(size);
        z.y(arrayList3, sb2);
        String sb3 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
        return sb3;
    }

    public static String c(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter("|", "marginPrefix");
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter("", "newIndent");
        Intrinsics.checkNotNullParameter("|", "marginPrefix");
        if (!n.k("|")) {
            List<String> B = r.B(str);
            int size = (B.size() * 0) + str.length();
            f fVar = f.f21841a;
            int d5 = zr.p.d(B);
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            for (Object obj : B) {
                int i11 = i10 + 1;
                String str2 = null;
                if (i10 >= 0) {
                    String str3 = (String) obj;
                    if ((i10 != 0 && i10 != d5) || !n.k(str3)) {
                        int length = str3.length();
                        int i12 = 0;
                        while (true) {
                            if (i12 < length) {
                                if (!CharsKt__CharJVMKt.a(str3.charAt(i12))) {
                                    break;
                                }
                                i12++;
                            } else {
                                i12 = -1;
                                break;
                            }
                        }
                        if (i12 != -1 && n.o(i12, str3, "|", false)) {
                            str2 = str3.substring("|".length() + i12);
                            Intrinsics.checkNotNullExpressionValue(str2, "substring(...)");
                        }
                        if (str2 == null || (str2 = fVar.invoke(str2)) == null) {
                            str2 = str3;
                        }
                    }
                    if (str2 != null) {
                        arrayList.add(str2);
                    }
                    i10 = i11;
                } else {
                    zr.p.h();
                    throw null;
                }
            }
            StringBuilder sb2 = new StringBuilder(size);
            z.y(arrayList, sb2);
            String sb3 = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
            return sb3;
        }
        throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
    }
}
