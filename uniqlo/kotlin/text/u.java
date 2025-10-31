package kotlin.text;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: _Strings.kt */
/* loaded from: classes2.dex */
public class u extends s {
    @NotNull
    public static final ArrayList V(@NotNull CharSequence charSequence) {
        int i10;
        boolean z10;
        int i11;
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        t transform = t.f21847a;
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        mp.t.h(4, 4);
        int length = charSequence.length();
        int i12 = length / 4;
        if (length % 4 == 0) {
            i10 = 0;
        } else {
            i10 = 1;
        }
        ArrayList arrayList = new ArrayList(i12 + i10);
        int i13 = 0;
        while (true) {
            if (i13 >= 0 && i13 < length) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                int i14 = i13 + 4;
                if (i14 >= 0 && i14 <= length) {
                    i11 = i14;
                } else {
                    i11 = length;
                }
                arrayList.add(transform.invoke(charSequence.subSequence(i13, i11)));
                i13 = i14;
            } else {
                return arrayList;
            }
        }
    }

    @NotNull
    public static final String W(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int length = str.length() - 1;
        if (length < 0) {
            length = 0;
        }
        return X(length, str);
    }

    @NotNull
    public static final String X(int i10, @NotNull String str) {
        boolean z10;
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            int length = str.length();
            if (i10 > length) {
                i10 = length;
            }
            String substring = str.substring(0, i10);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            return substring;
        }
        throw new IllegalArgumentException(androidx.activity.b.c("Requested character count ", i10, " is less than zero.").toString());
    }
}
