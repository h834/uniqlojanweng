package w9;

import com.fastretailing.data.account.entity.Account;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.x;
import zr.o;
import zr.q;

/* compiled from: PaymentMemberMapper.kt */
/* loaded from: classes.dex */
public final class b implements x<x9.b, Account> {
    @NotNull
    public static x9.b d(@NotNull Account entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        return new x9.b(String.valueOf(entity.getResult().getMemberId()), String.valueOf(entity.getResult().getBasketId()));
    }

    @Override // w7.x
    public final /* bridge */ /* synthetic */ x9.b a(Account account) {
        return d(account);
    }

    @Override // w7.x
    @NotNull
    public final List<x9.b> b(@NotNull List<? extends Account> entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        List<? extends Account> list = entities;
        ArrayList arrayList = new ArrayList(q.i(list));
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
        return o.b(d(entity));
    }
}
