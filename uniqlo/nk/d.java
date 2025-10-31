package nk;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.b0;
import zr.q;

/* compiled from: FavoriteProductItem.kt */
/* loaded from: classes2.dex */
public final class d {
    @NotNull
    public static final ArrayList a(@NotNull List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<b> list2 = list;
        ArrayList arrayList = new ArrayList(q.i(list2));
        for (b bVar : list2) {
            b a10 = b.a(bVar, b0.f39229a);
            a10.J = bVar.J;
            arrayList.add(a10);
        }
        return arrayList;
    }
}
