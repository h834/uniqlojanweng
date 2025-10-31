package gl;

import com.fastretailing.data.cms.entity.CmsInfoChildren;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.x;

/* compiled from: TickerMapper.kt */
/* loaded from: classes2.dex */
public final class u implements x<hl.h, CmsInfoChildren> {
    @NotNull
    public static hl.h d(@NotNull CmsInfoChildren entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        return new hl.h(entity.getUrl(), entity.getMessageOne(), "", "");
    }

    @Override // w7.x
    public final /* bridge */ /* synthetic */ hl.h a(CmsInfoChildren cmsInfoChildren) {
        return d(cmsInfoChildren);
    }

    @Override // w7.x
    @NotNull
    public final List<hl.h> b(@NotNull List<? extends CmsInfoChildren> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        List<? extends CmsInfoChildren> list = entities;
        ArrayList arrayList = new ArrayList(zr.q.i(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(d((CmsInfoChildren) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        CmsInfoChildren entity = (CmsInfoChildren) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        return zr.o.b(d(entity));
    }
}
