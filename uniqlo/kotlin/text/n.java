package kotlin.text;

import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import zr.g0;

/* compiled from: StringsJVM.kt */
/* loaded from: classes2.dex */
public class n extends m {
    public static final boolean h(String str, CharSequence charSequence) {
        boolean z10 = str instanceof String;
        if (z10 && charSequence != null) {
            return str.contentEquals(charSequence);
        }
        if (z10 && (charSequence instanceof String)) {
            return Intrinsics.a(str, charSequence);
        }
        if (str != charSequence) {
            if (str != null && charSequence != null && str.length() == charSequence.length()) {
                int length = str.length();
                for (int i10 = 0; i10 < length; i10++) {
                    if (str.charAt(i10) == charSequence.charAt(i10)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static boolean i(String str, String suffix) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        return str.endsWith(suffix);
    }

    public static final boolean j(String str, String str2, boolean z10) {
        if (str == null) {
            if (str2 == null) {
                return true;
            }
            return false;
        }
        if (!z10) {
            return str.equals(str2);
        }
        return str.equalsIgnoreCase(str2);
    }

    public static final boolean k(@NotNull CharSequence charSequence) {
        boolean z10;
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return true;
        }
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Iterable intRange = new IntRange(0, charSequence.length() - 1);
        if (!(intRange instanceof Collection) || !((Collection) intRange).isEmpty()) {
            Iterator it = intRange.iterator();
            while (it.hasNext()) {
                if (!CharsKt__CharJVMKt.a(charSequence.charAt(((g0) it).nextInt()))) {
                    z10 = false;
                    break;
                }
            }
        }
        z10 = true;
        if (z10) {
            return true;
        }
        return false;
    }

    public static final boolean l(@NotNull String str, int i10, @NotNull String other, int i11, int i12, boolean z10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (!z10) {
            return str.regionMatches(i10, other, i11, i12);
        }
        return str.regionMatches(z10, i10, other, i11, i12);
    }

    public static String m(String str, char c10, char c11) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String replace = str.replace(c10, c11);
        Intrinsics.checkNotNullExpressionValue(replace, "replace(...)");
        return replace;
    }

    public static String n(String str, String oldValue, String newValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(oldValue, "oldValue");
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        int u = r.u(0, str, oldValue, false);
        if (u >= 0) {
            int length = oldValue.length();
            int i10 = 1;
            if (length >= 1) {
                i10 = length;
            }
            int length2 = newValue.length() + (str.length() - length);
            if (length2 >= 0) {
                StringBuilder sb2 = new StringBuilder(length2);
                int i11 = 0;
                do {
                    sb2.append((CharSequence) str, i11, u);
                    sb2.append(newValue);
                    i11 = u + length;
                    if (u >= str.length()) {
                        break;
                    }
                    u = r.u(u + i10, str, oldValue, false);
                } while (u > 0);
                sb2.append((CharSequence) str, i11, str.length());
                String sb3 = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
                return sb3;
            }
            throw new OutOfMemoryError();
        }
        return str;
    }

    public static final boolean o(int i10, @NotNull String str, @NotNull String prefix, boolean z10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        if (!z10) {
            return str.startsWith(prefix, i10);
        }
        return l(str, i10, prefix, 0, prefix.length(), z10);
    }

    public static boolean p(String str, String prefix) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return str.startsWith(prefix);
    }
}
