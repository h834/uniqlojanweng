package l9;

import java.text.Normalizer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* compiled from: StringExt.kt */
/* loaded from: classes.dex */
public interface g {

    /* compiled from: StringExt.kt */
    /* loaded from: classes.dex */
    public static final class a {
        public static boolean a(@NotNull String receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            return new Regex("^[0-9]+$").c(receiver);
        }

        public static boolean b(@NotNull g gVar, @NotNull String receiver) {
            boolean z10;
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (receiver.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 || gVar.k(receiver)) {
                return true;
            }
            return false;
        }

        @NotNull
        public static String c(@NotNull String receiver) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            String normalize = Normalizer.normalize(receiver, Normalizer.Form.NFKC);
            Intrinsics.checkNotNullExpressionValue(normalize, "normalize(...)");
            return normalize;
        }

        @NotNull
        public static String d(@NotNull String receiver) {
            boolean z10;
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            char[] charArray = receiver.toCharArray();
            Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
            String str = "";
            for (char c10 : charArray) {
                short s10 = (short) c10;
                StringBuilder o10 = a0.a.o(str);
                if (12353 <= s10 && s10 < 12439) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    c10 = (char) (s10 + 96);
                }
                o10.append(c10);
                str = o10.toString();
            }
            return str;
        }

        public static boolean e(@NotNull String receiver) {
            int i10;
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            int length = receiver.length();
            if (length == 0) {
                return true;
            }
            try {
                String substring = receiver.substring(0, Math.min(length, 2));
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                i10 = Integer.parseInt(substring);
            } catch (Exception e10) {
                vt.a.f33658a.h(e10);
                i10 = 0;
            }
            if (length == 1) {
                if (i10 >= 0 && i10 < 2) {
                    return true;
                }
            } else if (1 <= i10 && i10 < 13) {
                return true;
            }
            return false;
        }
    }

    boolean k(@NotNull String str);
}
