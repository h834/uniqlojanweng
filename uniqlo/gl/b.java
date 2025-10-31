package gl;

import com.fastretailing.data.account.entity.Account;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.x;

/* compiled from: MemberMapper.kt */
/* loaded from: classes2.dex */
public final class b implements x<hl.b, Account> {
    @NotNull
    public static hl.b d(@NotNull Account entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        return new hl.b(String.valueOf(entity.getResult().getMemberId()), String.valueOf(entity.getResult().getBasketId()), entity.getResult().getMergeNotifyFlag(), entity.getResult().getUqPayInvalidated());
    }

    @Override // w7.x
    public final /* bridge */ /* synthetic */ hl.b a(Account account) {
        return d(account);
    }

    @Override // w7.x
    @NotNull
    public final List<hl.b> b(@NotNull List<? extends Account> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        List<? extends Account> list = entities;
        ArrayList arrayList = new ArrayList(zr.q.i(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(d((Account) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        Account entity = (Account) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        return zr.o.b(d(entity));
    }
}
