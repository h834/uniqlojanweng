package okhttp3.logging;

import java.io.EOFException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mt.g;
import org.jetbrains.annotations.NotNull;

/* compiled from: utf8.kt */
@Metadata
/* loaded from: classes2.dex */
public final class Utf8Kt {
    public static final boolean a(@NotNull g gVar) {
        long j10;
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        try {
            g gVar2 = new g();
            long j11 = gVar.f23741b;
            if (j11 > 64) {
                j10 = 64;
            } else {
                j10 = j11;
            }
            gVar.i0(0L, j10, gVar2);
            int i10 = 0;
            while (i10 < 16) {
                i10++;
                if (!gVar2.z()) {
                    int I0 = gVar2.I0();
                    if (Character.isISOControl(I0) && !Character.isWhitespace(I0)) {
                        return false;
                    }
                } else {
                    return true;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
