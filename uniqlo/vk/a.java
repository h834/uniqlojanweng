package vk;

import com.fastretailing.data.iq.entity.IqConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.x;
import zr.o;
import zr.q;

/* compiled from: IqConfigMapper.kt */
/* loaded from: classes2.dex */
public final class a implements x<wk.a, IqConfig> {
    @NotNull
    public static wk.a d(@NotNull IqConfig entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        return new wk.a(entity.getIcon(), entity.getBubble(), entity.getPage());
    }

    @Override // w7.x
    public final /* bridge */ /* synthetic */ wk.a a(IqConfig iqConfig) {
        return d(iqConfig);
    }

    @Override // w7.x
    @NotNull
    public final List<wk.a> b(@NotNull List<? extends IqConfig> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        List<? extends IqConfig> list = entities;
        ArrayList arrayList = new ArrayList(q.i(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(d((IqConfig) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        IqConfig entity = (IqConfig) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        return o.b(d(entity));
    }
}
