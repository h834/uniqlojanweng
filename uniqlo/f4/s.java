package f4;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import c2.a;

/* compiled from: SubtitleViewUtils.java */
/* loaded from: classes.dex */
public final class s {
    public static void a(a.C0081a c0081a) {
        boolean z10;
        c0081a.f7052k = -3.4028235E38f;
        c0081a.f7051j = Integer.MIN_VALUE;
        CharSequence charSequence = c0081a.f7043a;
        if (charSequence instanceof Spanned) {
            if (!(charSequence instanceof Spannable)) {
                c0081a.f7043a = SpannableString.valueOf(charSequence);
            }
            CharSequence charSequence2 = c0081a.f7043a;
            charSequence2.getClass();
            Spannable spannable = (Spannable) charSequence2;
            for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                if (!(obj instanceof AbsoluteSizeSpan) && !(obj instanceof RelativeSizeSpan)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    spannable.removeSpan(obj);
                }
            }
        }
    }

    public static float b(float f10, int i10, int i11, int i12) {
        float f11;
        if (f10 == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    return -3.4028235E38f;
                }
                return f10;
            }
            f11 = i11;
        } else {
            f11 = i12;
        }
        return f10 * f11;
    }
}
