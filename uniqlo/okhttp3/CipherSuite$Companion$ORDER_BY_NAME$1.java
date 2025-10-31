package okhttp3;

import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CipherSuite.kt */
@Metadata
/* loaded from: classes2.dex */
public final class CipherSuite$Companion$ORDER_BY_NAME$1 implements Comparator<String> {
    /* JADX WARN: Code restructure failed: missing block: B:11:?, code lost:
    
        return -1;
     */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(String str, String str2) {
        String a10 = str;
        String b9 = str2;
        Intrinsics.checkNotNullParameter(a10, "a");
        Intrinsics.checkNotNullParameter(b9, "b");
        int min = Math.min(a10.length(), b9.length());
        int i10 = 4;
        while (true) {
            if (i10 < min) {
                char charAt = a10.charAt(i10);
                char charAt2 = b9.charAt(i10);
                if (charAt != charAt2) {
                    if (Intrinsics.f(charAt, charAt2) >= 0) {
                        return 1;
                    }
                } else {
                    i10++;
                }
            } else {
                int length = a10.length();
                int length2 = b9.length();
                if (length != length2) {
                    if (length >= length2) {
                        return 1;
                    }
                } else {
                    return 0;
                }
            }
        }
    }
}
