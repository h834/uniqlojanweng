package w9;

import com.fastretailing.data.account.entity.AccountLinkageResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.x;
import zr.o;
import zr.q;

/* compiled from: PaymentAccountSettingMapper.kt */
/* loaded from: classes.dex */
public final class a implements x<x9.a, Pair<? extends Boolean, ? extends AccountLinkageResult>> {
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static x9.a d(@NotNull Pair entity) {
        String str;
        Intrinsics.checkNotNullParameter(entity, "entity");
        AccountLinkageResult accountLinkageResult = (AccountLinkageResult) entity.f21785b;
        if (accountLinkageResult == null || (str = accountLinkageResult.getDeviceId()) == null) {
            str = "";
        }
        return new x9.a(str);
    }

    @Override // w7.x
    public final /* bridge */ /* synthetic */ x9.a a(Pair<? extends Boolean, ? extends AccountLinkageResult> pair) {
        return d(pair);
    }

    @Override // w7.x
    @NotNull
    public final List<x9.a> b(@NotNull List<? extends Pair<? extends Boolean, ? extends AccountLinkageResult>> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        List<? extends Pair<? extends Boolean, ? extends AccountLinkageResult>> list = entities;
        ArrayList arrayList = new ArrayList(q.i(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(d((Pair) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        Pair entity = (Pair) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        return o.b(d(entity));
    }
}
