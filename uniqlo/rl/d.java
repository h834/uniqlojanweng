package rl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NormalizedOrderStatusData.kt */
/* loaded from: classes2.dex */
public final class d {
    public static final boolean a(@NotNull List list, @NotNull ArrayList others) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(others, "others");
        if (list.size() > others.size()) {
            return false;
        }
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 >= 0) {
                if (!((c) obj).equals(others.get(i10))) {
                    return false;
                }
                i10 = i11;
            } else {
                zr.p.h();
                throw null;
            }
        }
        return true;
    }
}
