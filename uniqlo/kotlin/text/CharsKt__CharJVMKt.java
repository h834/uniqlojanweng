package kotlin.text;

import kotlin.Metadata;
import kotlin.ranges.IntRange;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CharJVM.kt */
@Metadata
/* loaded from: classes2.dex */
public class CharsKt__CharJVMKt {
    public static final boolean a(char c10) {
        if (!Character.isWhitespace(c10) && !Character.isSpaceChar(c10)) {
            return false;
        }
        return true;
    }

    public static int checkRadix(int i10) {
        boolean z10;
        IntRange intRange = new IntRange(2, 36);
        if (2 <= i10 && i10 <= intRange.f21808b) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return i10;
        }
        StringBuilder l10 = a2.p.l("radix ", i10, " was not in valid range ");
        l10.append(new IntRange(2, 36));
        throw new IllegalArgumentException(l10.toString());
    }
}
