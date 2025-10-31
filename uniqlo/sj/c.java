package sj;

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

/* compiled from: AccountSettingMapper.kt */
/* loaded from: classes2.dex */
public final class c implements x<tj.a, Pair<? extends Boolean, ? extends AccountLinkageResult>> {
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static tj.a d(@NotNull Pair entity) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String deviceId;
        String sub;
        String accountEmail;
        String ecMemberId;
        Intrinsics.checkNotNullParameter(entity, "entity");
        AccountLinkageResult accountLinkageResult = (AccountLinkageResult) entity.f21785b;
        if (accountLinkageResult == null || (ecMemberId = accountLinkageResult.getEcMemberId()) == null) {
            str = "";
        } else {
            str = ecMemberId;
        }
        boolean booleanValue = ((Boolean) entity.f21784a).booleanValue();
        AccountLinkageResult accountLinkageResult2 = (AccountLinkageResult) entity.f21785b;
        if (accountLinkageResult2 == null || (accountEmail = accountLinkageResult2.getAccountEmail()) == null) {
            str2 = "";
        } else {
            str2 = accountEmail;
        }
        if (accountLinkageResult2 == null || (sub = accountLinkageResult2.getSub()) == null) {
            str3 = "";
        } else {
            str3 = sub;
        }
        if (accountLinkageResult2 == null || (deviceId = accountLinkageResult2.getDeviceId()) == null) {
            str4 = "";
        } else {
            str4 = deviceId;
        }
        if (accountLinkageResult2 != null) {
            str5 = accountLinkageResult2.getPayStatus();
        } else {
            str5 = null;
        }
        return new tj.a(str, str2, str3, str4, str5, booleanValue);
    }

    @Override // w7.x
    public final /* bridge */ /* synthetic */ tj.a a(Pair<? extends Boolean, ? extends AccountLinkageResult> pair) {
        return d(pair);
    }

    @Override // w7.x
    @NotNull
    public final List<tj.a> b(@NotNull List<? extends Pair<? extends Boolean, ? extends AccountLinkageResult>> entities) {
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
