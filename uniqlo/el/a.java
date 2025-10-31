package el;

import j8.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.x;
import zr.q;

/* compiled from: MappingMapper.kt */
/* loaded from: classes2.dex */
public final class a implements x<fl.a, j8.a> {
    @Override // w7.x
    public final fl.a a(j8.a aVar) {
        j8.a entity = aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    @Override // w7.x
    @NotNull
    public final List<fl.a> b(@NotNull List<? extends j8.a> list) {
        throw a0.a.p(list, "entities", "The operation is not supported.");
    }

    @Override // w7.x
    public final List c(j8.a entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        List<l> a10 = entity.a().a();
        ArrayList arrayList = new ArrayList(q.i(a10));
        for (l lVar : a10) {
            arrayList.add(new fl.a(lVar.e(), lVar.c(), lVar.a(), lVar.d(), lVar.b()));
        }
        return arrayList;
    }
}
